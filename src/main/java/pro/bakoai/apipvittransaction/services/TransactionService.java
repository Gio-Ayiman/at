package pro.bakoai.apipvittransaction.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.exceptions.EntityNotFoundException;
import pro.bakoai.apipvittransaction.core.exceptions.ExistingTransactionReferenceException;
import pro.bakoai.apipvittransaction.core.exceptions.NullEntityException;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.core.utils.Const;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.*;
import pro.bakoai.apipvittransaction.entities.request.CollectionAirtelRequest;
import pro.bakoai.apipvittransaction.entities.request.DisbursementAirtelRequest;
import pro.bakoai.apipvittransaction.enums.*;
import pro.bakoai.apipvittransaction.http.entities.CollectionResponse;
import pro.bakoai.apipvittransaction.http.entities.DisbursementResponse;
import pro.bakoai.apipvittransaction.http.services.AirtelService;
import pro.bakoai.apipvittransaction.mappers.TransactionMapper;
import pro.bakoai.apipvittransaction.repositories.TransactionFinalRepository;
import pro.bakoai.apipvittransaction.repositories.TransactionHistoryRepository;
import pro.bakoai.apipvittransaction.repositories.TransactionRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static pro.bakoai.apipvittransaction.enums.Service.RESTFUL;
import static pro.bakoai.apipvittransaction.enums.Service.RESTLINK;

@Service
@Slf4j
@Transactional
@RequiredArgsConstructor
public class TransactionService {
    private final TransactionMapper transactionMapper;
    private final TransactionRepository transactionRepository;
    private final TransactionFinalRepository transactionFinalRepository;
    private final TransactionHistoryRepository transactionHistoryRepository;
    private final AccountOperationService accountOperationService;
    private final AirtelService airtelService;
    private final FeeScheduleService feeScheduleService;
    private final KYCService kycService;
    private final TransactionUrlService transactionUrlService;

    public TransactionRequest getOne(Long id) {
        log.info("### TransactionService.getOne({})", id);

        if (id == null) {
            log.error("### ERROR. TransactionService.getOne: TransactionId is null");
            throw new NullEntityException(Long.class);
        }

        Optional<Transaction> transaction = getEntity(id);
        Optional<TransactionFinal> transactionFinal = transactionFinalRepository.findById(id);
        Optional<TransactionHistory> transactionHistory = transactionHistoryRepository.findById(id);

        if (transaction.isPresent() && (transactionFinal.isEmpty() && transactionHistory.isEmpty())) {
            return transactionMapper.toTransactionRequest(transaction.get());
        } else if (transactionFinal.isPresent() && transactionHistory.isEmpty()) {
            return transactionMapper.toTransactionRequest(transactionFinal.get());
        } else if (transactionHistory.isPresent()) {
            return transactionMapper.toTransactionRequest(transactionHistory.get());
        }


        throw new UnprocessableOperationException(ErrorEnum.AMBIGUOUS_TRANSACTION, "Transaction with id " + id + " is ambiguous");
    }

    public Optional<Transaction> getEntity(Long id) {
        log.info("### TransactionService.getEntity({})", id);

        return transactionRepository.findById(id);
    }

    public Boolean updateTransactionStatus(String referenceId, TransactionStatus status) {
        log.info("### TransactionService.updateTransactionStatus({})", referenceId);

        Optional<Transaction> optionalTransaction = transactionRepository.findByReferenceId(referenceId);

        if (optionalTransaction.isEmpty()) {
            log.error("### ERROR. TransactionService.updateTransactionStatus: Transaction with reference {} not found", referenceId);
            throw new EntityNotFoundException(Transaction.class);
        }

        Transaction transaction = optionalTransaction.get();
        Transaction updated = transactionMapper.updateTransactionStatus(transaction, status, "CALLBACK");
        transactionFinalRepository.save(transactionMapper.toTransactionFinal(updated));

        transactionRepository.delete(transaction);

        Boolean isDeleted = transactionRepository.findById(transaction.getId()).isEmpty();
        Boolean isSaved = transactionFinalRepository.findById(transaction.getId()).isPresent();

        double totalAmount = 0.0;
        if (transaction.getCharge().equals(TransactionCharge.MERCHANT))
            totalAmount = transaction.getAmount() - transaction.getFees();


        if (status.equals(TransactionStatus.SUCCESS)) {
            Double balanceBefore = accountOperationService.getOneByCode(transaction.getOperationAccount()).getBalance();
            Double balanceAfter;

            if (transaction.getOperation().equals(TransactionOperation.PAYMENT)) {
                AccountOperation operation = accountOperationService.updateBalance(transaction.getOperationAccount(), totalAmount, Sens.CREDIT);
                balanceAfter = operation.getBalance();
                return ((isDeleted && isSaved) && (balanceBefore + transaction.getAmount() == balanceAfter));
            }
        }

        return (isDeleted && isSaved);
    }

    public Object makeTransaction(TransactionRequest request) {
        log.info("### TransactionService.makeAirtelTransaction({})", request);

        if (request == null) {
            log.error("### ERROR. TransactionService.makeAirtelTransaction: entity passed is null : {}", TransactionRequest.class.getSimpleName());
            throw new NullEntityException(TransactionRequest.class);
        }


        Transaction transaction = transactionMapper.createTransaction(request, request.getTransAccountOperation());
        checkTransactionReference(transaction);


        return switchOperationAndSave(transaction);
    }


    //    @Scheduled(cron = "${transaction.migration.cron}")
    public void migrateTransactionsToHistory() {
        log.info("### TransactionService.migrateTransactionsToHistory()");

        LocalDateTime start = LocalDateTime.now().minusDays(30);
        List<TransactionFinal> transactions = transactionFinalRepository.findAllByCreatedAtBetween(start, LocalDateTime.now());

        transactions.forEach(transaction -> {
            transactionHistoryRepository.save(transactionMapper.toTransactionHistory(transaction));
            transactionFinalRepository.delete(transaction);
        });
    }

    private Object switchOperationAndSave(Transaction transaction) {
        AccountOperation accountOperation = accountOperationService.getOneByCode(transaction.getOperationAccount());
        Double fees = calculateFees(transaction, accountOperation);
        Double finalAmount = calculateFinalAmount(transaction, fees);

        String reference = generateAirtelReferenceId(transaction);
        transaction.setOperatorTransactionId(reference);

        if (transaction.getOperator().equals(Operator.AIRTEL_MONEY)) {

            // IF TRANSACTION IS OF PAIEMENT TYPE
            if (transaction.getOperation().equals(TransactionOperation.PAYMENT)) {

                // IF TRANSACTION IS REST_LINK
                if (transaction.getService().equals(RESTLINK)) {
                    return transactionUrlService.createRestLinkTransaction(transaction, accountOperation, fees);
                }

                if (transaction.getService().equals(RESTFUL)) {
                    CollectionAirtelRequest request = transactionMapper.toCollectionAirtelRequest(transaction, transaction.getCountry(), finalAmount);
                    CollectionResponse response = airtelService.collection(request, transaction.getCountry(), transaction.getCurrency());

                    if (response.getStatus().getIsSuccess()) {
                        transaction.setFees(fees);
                        transactionRepository.save(transaction);
                    }

                    return transactionMapper.toTransactionResponse(response, transaction.getOperationAccount(), response.getReferenceId(), transaction.getOperator(), TransactionOperation.PAYMENT);
                }


            }

            // IF TRANSACTION IS OF RENDU_MONNAIE TYPE
            if (transaction.getOperation().equals(TransactionOperation.GIVE_CHANGE)) {
                if (canProceedTransactionForCustomer(Operator.AIRTEL_MONEY, transaction.getCountry(), transaction.getCurrency(), transaction.getMsisdn())) {

                    DisbursementAirtelRequest request = transactionMapper.toDisbursementAirtelRequest(transaction, transaction.getCountry(), finalAmount);
                    DisbursementResponse response = airtelService.disbursement(request, transaction.getCountry(), transaction.getCurrency());

                    if (response.getStatus().getIsSuccess()) {
                        transaction.setStatus(TransactionStatus.SUCCESS);
                        TransactionFinal transactionFinal = transactionMapper.toTransactionFinal(transaction);
                        transactionFinalRepository.save(transactionFinal);
                    }

                    return transactionMapper.toTransactionResponse(response, transaction.getOperationAccount(), response.getReferenceId(), transaction.getOperator(), TransactionOperation.GIVE_CHANGE);
                }
            } else {
                throw new UnprocessableOperationException(ErrorEnum.OPERATOR_FEATURE_NOT_IMPLEMENTED, String.format(ErrorEnum.UNPROCESSABLE_OPERATION.getMessage(), transaction.getOperation(), transaction.getOperator()));
            }

        } else {
            throw new UnprocessableOperationException(ErrorEnum.OPERATOR_FEATURE_NOT_IMPLEMENTED, String.format(ErrorEnum.UNPROCESSABLE_OPERATION.getMessage(), transaction.getOperation(), transaction.getOperator()));
        }

        return null;
    }

    public void validateTransactionUrl(String urlKey, String customerAccountNumber) {
        log.info("### TransactionService.validateTransactionUrl({})", urlKey);

        TransactionUrl transactionUrl = transactionUrlService.validateTransactionLink(urlKey, customerAccountNumber);
        Transaction transaction = transactionUrlService.toTransaction(transactionUrl);

        AccountOperation accountOperation = accountOperationService.getOneByCode(transaction.getOperationAccount());
        Double finalAmount = transaction.getAmount() + transaction.getFees();

        if (transaction.getOperator().equals(Operator.AIRTEL_MONEY)) {
            CollectionAirtelRequest request = transactionMapper.toCollectionAirtelRequest(transaction, transaction.getCountry(), finalAmount);
            CollectionResponse response = airtelService.collection(request, transaction.getCountry(), transaction.getCurrency());

            if (response.getStatus().getIsSuccess()) {
                transactionRepository.save(transaction);
                transactionUrlService.deleteTransactionUrl(transactionUrl);
            }
        } else {
            throw new UnprocessableOperationException(ErrorEnum.OPERATOR_FEATURE_NOT_IMPLEMENTED);
        }
    }


    public TransactionUrlResponse findTransactionUrlKey(String urlKey) {
        log.info("### TransactionService.findTransactionUrlKey({})", urlKey);

        return transactionUrlService.findByUrlKey(urlKey);
    }

    private Double calculateFees(Transaction transaction, AccountOperation accountOperation) {
        return feeScheduleService.feesCalculation(accountOperation, transaction.getOperation(), transaction.getOperator(), transaction.getAmount());
    }

    private Double calculateFinalAmount(Transaction transaction, Double fees) {
        return transaction.getCharge().equals(TransactionCharge.CUSTOMER) ?
                (transaction.getOperation().equals(TransactionOperation.PAYMENT) ? transaction.getAmount() + fees : transaction.getOperation().equals(TransactionOperation.GIVE_CHANGE) ? transaction.getAmount() - fees : transaction.getAmount())
                : transaction.getAmount();
    }

    private void checkTransactionReference(Transaction transaction) {
        Optional<Transaction> optionalTransaction = transactionRepository.findByReferenceId(transaction.getReferenceId());
        Optional<TransactionFinal> optionalTransactionFinal = transactionFinalRepository.findByReferenceId(transaction.getReferenceId());
        Optional<TransactionHistory> optionalTransactionHistory = transactionHistoryRepository.findByReferenceId(transaction.getReferenceId());

        LocalDateTime dateCompare = LocalDateTime.now().minusMonths(3);

        if (optionalTransaction.isPresent()) {

            if (optionalTransaction.get().getCreatedAt().isAfter(dateCompare)) {
                log.error("### ERROR. TransactionService.checkTransactionReference: Transaction with reference {} already exists", transaction.getReferenceId());
                throw new ExistingTransactionReferenceException(transaction.getReferenceId());
            }
        } else if (optionalTransactionFinal.isPresent()) {
            if (optionalTransactionFinal.get().getCreatedAt().isAfter(dateCompare)) {
                log.error("### ERROR. TransactionService.checkTransactionReference: Transaction with reference {} already exists", transaction.getReferenceId());
                throw new ExistingTransactionReferenceException(transaction.getReferenceId());
            }
        } else if (optionalTransactionHistory.isPresent()) {
            if (optionalTransactionHistory.get().getCreatedAt().isAfter(dateCompare)) {
                log.error("### ERROR. TransactionService.checkTransactionReference: Transaction with reference {} already exists", transaction.getReferenceId());
                throw new ExistingTransactionReferenceException(transaction.getReferenceId());
            }
        }

    }

    private boolean canProceedTransactionForCustomer(Operator operator, String country, String currency, String customerPhone) {
        if (operator.equals(Operator.AIRTEL_MONEY)) {
            KYCResponse kycResponse = kycService.getAirtelKyc(customerPhone, country, currency);


            if (kycResponse.getIsPinSet().equals(Boolean.FALSE)) {
                throw new UnprocessableOperationException(ErrorEnum.CUSTOMER_PIN_NOT_SET);
            }

            if (kycResponse.getIsBlocked().equals(Boolean.TRUE)) {
                throw new UnprocessableOperationException(ErrorEnum.CUSTOMER_BLOCKED);
            }

            return !kycResponse.getIsBlocked() && kycResponse.getPhoneNumber().equals(customerPhone);
        }

        return false;
    }

    private String generateAirtelReferenceId(Transaction transaction) {
        Long nextValSeq = transactionRepository.findNextTransactionRefSeq();

        String codeTransaction = transaction.getOperation()
                .equals(TransactionOperation.PAYMENT) ? Const.PAYMENT_CODE
                : transaction.getOperation().equals(TransactionOperation.GIVE_CHANGE) ? Const.GIVE_CHANGE_CODE : "";

        return Helper.generateUniqueTransRef(codeTransaction, nextValSeq);
    }


}
