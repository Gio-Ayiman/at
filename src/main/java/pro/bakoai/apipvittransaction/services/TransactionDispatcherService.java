package pro.bakoai.apipvittransaction.services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.*;
import pro.bakoai.apipvittransaction.entities.dtos.InternalTransactionStatusDto;
import pro.bakoai.apipvittransaction.enums.*;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.event.MerchantCallbackEvent;
import pro.bakoai.apipvittransaction.event.SendCallbackEvent;
import pro.bakoai.apipvittransaction.http.config.ApplicationProperties;

import java.time.LocalDateTime;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionDispatcherService {
    private final TransactionServiceV2 transactionService;
    private final TransactionTestServiceV2 transactionTestService;
    private final TransactionWebServiceV2 transactionWebService;
    private final CommonTransactionService commonTransactionService;
    private final ApplicationProperties applicationProperties;
    private final ApplicationEventPublisher eventPublisher;

    @PersistenceContext
    private EntityManager entityManager;

    public Object dispatchTransaction(TransactionRequest request) {
        log.info("TransactionDispatcherService.dispatchTransaction()");

        commonTransactionService.checkTransactionReference(request.getTransRef(), request.getTransAccountOperation(), request.getTransOperation());
        Boolean isTestAccount = commonTransactionService.isTestAccount(request.getTransAccountOperation());

        if (isTestAccount && request.getTransService().equals(pro.bakoai.apipvittransaction.enums.Service.RESTFUL)) {
            log.info("Detected test account for operation code: {}", request.getTransAccountOperation());
            return processTestTransaction(request);
        }

        return switch (request.getTransService()) {
            case WEB, RESTLINK, VISA_MASTERCARD -> processWebTransaction(request, isTestAccount);
            case RESTFUL -> processRestTransaction(request);
        };
    }

    public Transaction initiateTransaction(TransactionRequest request) {
        AccountOperation accountOperation = commonTransactionService.getAccountOperationFromRequest(request);

        if (request.getTransAmount() + accountOperation.getBalance() > accountOperation.getMaxBalance()) {
            log.error("### ERROR TransactionWebService.createWebTransaction() : Operation Account balance has been reached");
            throw new UnprocessableOperationException(ErrorEnum.OPERATION_ACCOUNT_BALANCE_REACHED);
        }

        Transaction transaction = commonTransactionService.createTransactionFromRequest(request, accountOperation);

        Double fees = Helper.calculateRoundedFees(commonTransactionService.calculateFees(transaction, accountOperation));
        Double opFees = Helper.calculateRoundedFees(commonTransactionService.calculateOperatorFees(transaction));

        TransactionAmounts transactionAmounts = Helper.getTransactionAmount(transaction, fees, opFees);
        log.info("TRANSACTION AMOUNT => {}", transactionAmounts);

        if (request.getTransService().equals(pro.bakoai.apipvittransaction.enums.Service.VISA_MASTERCARD))
            transaction.setOperator(Operator.VISA_MASTERCARD);

        String reference = Helper.generateOperatorReference(entityManager, transaction);
        transaction.setOperatorTransactionId(reference);
        transaction.setFees(fees);
        transaction.setOpFees(opFees);
        transaction.setAccountOperation(accountOperation);
        transaction.setAmountReversed(Math.abs(transactionAmounts.getAmountToReversed()));
        transaction.setAmountSentToOperator(Math.abs(transactionAmounts.getAmountSentToOperator()));
        transaction.setMerchantFinalTransaction(Boolean.FALSE);


//        Double currentAccountBalance = commonTransactionService.getCurrentBalance(accountOperation);
        Double currentAccountBalance = Helper.getCurrentAccountBalance(entityManager, accountOperation);
        Helper.checkAccountBalance(transaction, accountOperation, fees, opFees, currentAccountBalance, entityManager);
        Helper.checkMinAmount(transaction.getAmountSentToOperator(), commonTransactionService.getMinAmount(transaction.getOperator()));

        if (Helper.isRepatriationAccountIsMerchant(entityManager, accountOperation)) {
            log.info("PHYSICAL MERCHANT TRANSACTION");
            transaction.setType(TransactionType.C2B);
            transaction.setMerchantFinalTransaction(Boolean.TRUE);
            transaction.setChecked(Boolean.TRUE);
        }

        if (transaction.getOperation().equals(TransactionOperation.PHYSICAL_PAYMENT)) {
            transaction.setMerchantFinalTransaction(Boolean.TRUE);
            transaction.setChecked(Boolean.TRUE);
        }


        return transaction;
    }


    public Object processTestTransaction(TransactionRequest request) {
        log.info("processTestTransaction");
        Transaction transaction = initiateTransaction(request);
        TransactionTest transactionTest = commonTransactionService.toTransactionTest(transaction);

        return transactionTestService.processTransaction(transactionTest);
    }

    public Object processRestTransaction(TransactionRequest request) {
        Transaction transaction = initiateTransaction(request);

        switch (transaction.getOperator()) {
            case AIRTEL_MONEY -> {
                return transactionService.processAirtelTransaction(transaction);
            }
            case MOOV_MONEY -> {
                return transactionService.processMoovTransaction(transaction);
            }

            default -> throw new UnprocessableOperationException(ErrorEnum.OPERATOR_FEATURE_NOT_IMPLEMENTED);
        }
    }

    public Object processWebTransaction(TransactionRequest request, boolean isTest) {
        Transaction transaction = initiateTransaction(request);

        Long nextSequenceValue = Helper.getSequenceNextVal(entityManager, SequenceName.TRANSACTION_URL_REF_SEQ.getValue());
        String failedRedirectionUrl = commonTransactionService.getUrlValue(transaction.getFailedRedirectionUrlCode());
        String redirectionUrl = commonTransactionService.getUrlValue(transaction.getRedirectionUrlCode());

        return transactionWebService.processWebTransaction(transaction, failedRedirectionUrl, redirectionUrl, nextSequenceValue, isTest);
    }


    public TransactionUrlResponse findByUrlKey(String urlKey) {
        return transactionWebService.findByUrlKey(urlKey);
    }

    public void triggerTransactionUrl(String urlKey) {
        transactionWebService.initiateTransactionUrl(urlKey);
    }

    public Object validateWebTransaction(String urlKey, String customerAccountNumber, String operatorCode) {
        log.info("### TransactionWebServiceV2.validateTransactionLink({})", urlKey);

        Transaction transaction = null;
        Optional<Transaction> transactionUrl = commonTransactionService.findTransactionByUrlKey(urlKey);


        if (transactionUrl.isPresent()) {
            transaction = transactionUrl.get();

            if (transaction.getExpiresAt().isBefore(LocalDateTime.now()))
                throw new UnprocessableOperationException(ErrorEnum.TRANSACTION_EXPIRED);
            if (transaction.getIsUsed())
                throw new UnprocessableOperationException(ErrorEnum.TRANSACTION_LINK_USED);

            return transactionWebService.validateTransactionUrl(transaction);
        }

        throw new UnprocessableOperationException(ErrorEnum.TRANSACTION_NOT_FOUND);

    }

    public void updateTransactionOnCallbackResponse(CallbackResponse callbackResponse) {
        transactionService.updateTransactionOnCallbackResponse(callbackResponse);
    }

    public AbstractTransaction findByOperatorTransactionId(String transactionId) {


        Optional<AbstractTransaction> trans = transactionService.findByOperatorTransactionId(transactionId);
        if (trans.isPresent()) {
            return trans.get();
        }

        Optional<TransactionTest> transactionTest = transactionTestService.findByOperatorTransactionId(transactionId);

        if (transactionTest.isPresent()) {
            return transactionTest.get();
        }

        throw new UnprocessableOperationException(ErrorEnum.TRANSACTION_NOT_FOUND);
    }

    public AbstractTransaction updateTransactionStatus(AbstractTransaction transaction, InternalTransactionStatusDto status) {
        transaction.setStatus(status.getStatus());
        transaction.setUpdatedAt(LocalDateTime.now());
        transaction.setUpdatedBy("CALLBACK OR REFRESH STATUS");


        if (status.getMessage() != null) {
            transaction.setSms(status.getMessage());
        }

        transaction.setRealOperatorTransactionId(status.getRealReferenceId());

        if (status.getStatus().equals(TransactionStatus.SUCCESS)) {
            transaction.setResponseCode(applicationProperties.getTransactionSuccessCode());
        } else {
            transaction.setResponseCode(applicationProperties.getTransactionFailedCode());
        }

        if (transaction instanceof Transaction || transaction instanceof TransactionFinal || transaction instanceof TransactionHistory) {
            transactionService.save(transaction);
        }

        if (transaction.getOperation().equals(TransactionOperation.GIVE_CHANGE)) {
            if (transaction.getStatus().equals(TransactionStatus.FAILED) && status.getStatus().equals(TransactionStatus.SUCCESS)) {
                //TODO send notification email and whatsapp
            }
        }

        return transaction;
    }

    public boolean callbackHasAlreadySent(AbstractTransaction transaction, InternalTransactionStatusDto status) {
        log.info("#### TransactionDispatcherService.callbackHasAlreadySent");
        if (transaction.getStatus().equals(TransactionStatus.FAILED) && status.getStatus().equals(TransactionStatus.SUCCESS)) {
            AbstractTransaction transToSendCallback = updateTransactionStatus(transaction, status);

            if (transToSendCallback != null) {
                try {
                    eventPublisher.publishEvent(new SendCallbackEvent(this, transaction.getOperatorTransactionId()));
                } catch (Exception e) {
                    log.error("Error on sending callback to merchant", e);
                }
            }

            log.info("### Callback has already sent ####");

            return true;
        }

        if (transaction.getStatus().equals(TransactionStatus.SUCCESS) && status.getStatus().equals(TransactionStatus.FAILED)) {
            // TODO : Implement send alert by email or WhatsApp
            log.info("### Callback has already sent ####");
            return true;
        }

        return false;
    }
}
