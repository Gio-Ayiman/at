package pro.bakoai.apipvittransaction.services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.consts.Message;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.core.utils.Const;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.core.utils.PVitEncrypterService;
import pro.bakoai.apipvittransaction.entities.*;
import pro.bakoai.apipvittransaction.entities.request.CollectionAirtelRequest;
import pro.bakoai.apipvittransaction.entities.request.DisbursementAirtelRequest;
import pro.bakoai.apipvittransaction.enums.*;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.event.UpdateAccountCommissionBalanceEvent;
import pro.bakoai.apipvittransaction.event.UpdateBalanceEvent;
import pro.bakoai.apipvittransaction.http.entities.CollectionResponse;
import pro.bakoai.apipvittransaction.http.entities.DisbursementResponse;
import pro.bakoai.apipvittransaction.http.entities.request.TransactionMoovRequest;
import pro.bakoai.apipvittransaction.http.entities.response.TransactionMoovResponse;
import pro.bakoai.apipvittransaction.http.services.AirtelService;
import pro.bakoai.apipvittransaction.http.services.MoovService;
import pro.bakoai.apipvittransaction.mappers.TransactionMapper;
import pro.bakoai.apipvittransaction.repositories.TransactionFinalRepository;
import pro.bakoai.apipvittransaction.repositories.TransactionRepository;

import java.time.LocalDateTime;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionServiceV2 {
    private final ApplicationEventPublisher eventPublisher;
    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;
    private final AirtelService airtelService;
    private final MoovService moovService;
    private final TransactionFinalRepository transactionFinalRepository;
    private final PVitEncrypterService encrypterService;

    @PersistenceContext
    private EntityManager entityManager;

    @Value("${application.encryption-key}")
    private String encryptionKey;



    public Object processAirtelTransaction(Transaction transaction) {
        if (transaction.getOperation().equals(TransactionOperation.PHYSICAL_PAYMENT)) {
            transaction.setAmountReversed(transaction.getAmount());
        }

        Transaction saved = transactionRepository.save(transaction);

        switch (saved.getOperation()) {
            case PAYMENT, PHYSICAL_PAYMENT -> {
                return paymentTransaction(saved);
            }
            case GIVE_CHANGE -> {
                return giveChangeTransaction(saved);
            }
            default -> throw new UnprocessableOperationException(ErrorEnum.OPERATOR_FEATURE_NOT_IMPLEMENTED);
        }

    }

    public Object processMoovTransaction(Transaction transaction) {
        Transaction saved = transactionRepository.save(transaction);
        AccountOperation accountOperation = saved.getAccountOperation();
        TransactionMoovRequest transactionMoovRequest = transactionMapper.toMoovTransactionRequest(saved);

        if (accountOperation.getCredentialsClientId() != null && accountOperation.getCredentialsMerchantNumber() != null) {
            String thirdPartyId = encrypterService.decryptString(accountOperation.getCredentialsClientId());
            transactionMoovRequest.setThirdPartyId(thirdPartyId);
            transactionMoovRequest.setMerchantPhoneNumber(Helper.normalizeGabonPhoneNumber(accountOperation.getCredentialsMerchantNumber()));
        } else {
            if (Helper.isRepatriationAccountIsMerchant(entityManager, accountOperation) || transaction.getOperation().equals(TransactionOperation.PHYSICAL_PAYMENT)) {
                String phoneNumber = Helper.normalizeGabonPhoneNumber(
                        transaction.getOperation().equals(TransactionOperation.PHYSICAL_PAYMENT) ?
                                Helper.getPhoneNumberOfRepatriationAccountFromOperationAccountForPhysicalRepatriation(accountOperation) :
                                Helper.getPhoneNumberOfRepatriationAccountFromOperationAccount(accountOperation)
                );
                log.info("### MOOV MARCHAND REPATRIATION ({}, {})", phoneNumber, saved.getMsisdn());
                transactionMoovRequest = transactionMapper.toMoovTransactionRequest(saved, phoneNumber);
                saved = transactionRepository.save(saved);
            }
        }

        transactionMoovRequest.setCurrency(Const.XAF_CURRENCY);

        TransactionMoovResponse response = moovService.createTransaction(transactionMoovRequest);

        if (saved.getOperation().equals(TransactionOperation.GIVE_CHANGE)) {
            TransactionStatus status = TransactionStatus.valueOf(response.getStatus());
            saved.setStatus(status);
            saved.setUpdatedAt(LocalDateTime.now());
            saved.setSms(response.getMessage());
            saved.setRealOperatorTransactionId(response.getTransactionId());
            saved = transactionRepository.save(saved);
        }

        String message = getMessage(saved, response);
        return transactionMapper.toTransactionResponse(response, saved.getOperator(), saved.getOperationAccount(), saved.getTransactionId(), saved.getOperatorTransactionId(), message, saved.getOperation(), response.getCode() == 200 ? 200 : 400);

    }

    private Object giveChangeTransaction(Transaction transaction) {

        DisbursementAirtelRequest disbursementRequest = transactionMapper.toDisbursementAirtelRequest(transaction);

        AccountOperation account = transaction.getAccountOperation();
        if (account.getCredentialsClientId() != null && account.getCredentialsClientSecret() != null && account.getCredentialsPin() != null) {
            String clientId = encrypterService.decryptString(account.getCredentialsClientId());
            String clientSecret = encrypterService.decryptString(account.getCredentialsClientSecret());
            String pin = encrypterService.decryptString(account.getCredentialsPin());

            disbursementRequest.setClientId(clientId);
            disbursementRequest.setClientSecret(clientSecret);
            disbursementRequest.setPin(pin);
        }

        DisbursementResponse response = airtelService.disbursement(disbursementRequest, transaction.getCountry(), transaction.getCurrency());


        TransactionStatus status = response.getStatus().getStatus();
        transaction.setStatus(status);
        transaction.setUpdatedAt(LocalDateTime.now());
        log.info("Response message {}", response.getStatus().getMessage());

        transaction.setSms(response.getStatus().getMessage());

        Transaction updatedTransaction = transactionRepository.save(transaction);

        return transactionMapper.toTransactionResponse(response, updatedTransaction.getOperationAccount(), updatedTransaction.getTransactionId(),
                updatedTransaction.getOperatorTransactionId(), updatedTransaction.getOperator(), TransactionOperation.GIVE_CHANGE, response.getStatus().getIsSuccess() ? 200 : 400);
    }

    private Object paymentTransaction(Transaction transaction) {
        CollectionAirtelRequest collectionRequest = transactionMapper.toCollectionAirtelRequest(transaction);

        AccountOperation account = transaction.getAccountOperation();

        if (account.getCredentialsClientId() != null && account.getCredentialsClientSecret() != null) {
            String clientId = encrypterService.decryptString(account.getCredentialsClientId());
            String clientSecret = encrypterService.decryptString(account.getCredentialsClientSecret());

            collectionRequest.setClientId(clientId);
            collectionRequest.setClientSecret(clientSecret);
        }

        CollectionResponse response = airtelService.collection(collectionRequest, transaction.getCountry(), transaction.getCurrency());
        int code = 200;

        if (!response.getStatus().getIsSuccess()) {
            Optional<Transaction> failedTransaction = transactionRepository.findByOperatorTransactionId(transaction.getOperatorTransactionId());
            failedTransaction.get().setStatus(response.getStatus().getStatus());
            transactionRepository.save(failedTransaction.get());
            code = 400;
        }


        return transactionMapper.toTransactionResponse(response, transaction.getOperationAccount(), transaction.getTransactionId(),
                transaction.getOperatorTransactionId(), transaction.getOperator(), TransactionOperation.PAYMENT, code);
    }

    private static String getMessage(Transaction transaction, TransactionMoovResponse response) {
        String message = String.format(Message.PAYMENT_PENDING, transaction.getTransactionId());

        if (transaction.getOperation().equals(TransactionOperation.GIVE_CHANGE)) {
            message = response.getStatus().equals("SUCCESS") ? (response.getMessage() != null ? response.getMessage() : String.format(Message.GIVE_CHANGE_PAYMENT_SUCCESSFUL, transaction.getTransactionId())) :
                    String.format(Message.GIVE_CHANGE_PAYMENT_FAILED, transaction.getTransactionId());
        }

        return message;
    }

    public void updateRepatriationDoneField(String transactionId, Boolean value) {
        Optional<TransactionFinal> transactionFinal = transactionFinalRepository.findByOperatorTransactionId(transactionId);

        if (transactionFinal.isPresent()) {
            transactionFinal.get().setRepatriationIsDone(value);
            transactionFinalRepository.save(transactionFinal.get());
        }

    }

    public DisbursementResponse proceedDisbursementAirtel(DisbursementAirtelRequest request) {
        return airtelService.disbursement(request, request.getXCountry(), request.getCurrency());
    }

    @Transactional
    public void updateTransactionOnCallbackResponse(CallbackResponse callbackResponse) {
        log.info("updateTransactionOnCallbackResponse {}", callbackResponse);

        Optional<Transaction> transaction = transactionRepository.findByOperatorTransactionId(callbackResponse.getTransactionId());
        if (transaction.isPresent()) {
            log.info("{} founded in event", transaction.get().getOperatorTransactionId());
            transaction.get().setMerchantResponseCode(callbackResponse.getResponseCode());
            transactionRepository.save(transaction.get());
            return;
        }

        Optional<TransactionFinal> transactionFinal = transactionFinalRepository.findByOperatorTransactionId(callbackResponse.getTransactionId());
        transactionFinal.ifPresent(trans -> {
            log.info("{} founded in final", trans.getOperatorTransactionId());
            trans.setMerchantResponseCode(callbackResponse.getResponseCode());
            transactionFinalRepository.save(trans);
        });

    }

    public Optional<AbstractTransaction> findByOperatorTransactionId(String transactionId) {
        log.info("findByOperatorTransactionId {}", transactionId);

        Optional<AbstractTransaction> transaction = transactionRepository.findByOperatorTransactionId(transactionId)
                .map(t -> t);

        if (transaction.isPresent()) {
            return transaction;
        }

        return transactionFinalRepository.findByOperatorTransactionId(transactionId)
                .map(t -> t);
    }

    @Transactional
    public AbstractTransaction save(AbstractTransaction transaction) {
        log.info("Saving transaction {}", transaction.getOperatorTransactionId());

        if (transaction instanceof TransactionFinal) {
            return transactionFinalRepository.save((TransactionFinal) transaction);
        }

        if (transaction instanceof Transaction) {
            return transactionRepository.save((Transaction) transaction);
        }

        return null;
    }

}
