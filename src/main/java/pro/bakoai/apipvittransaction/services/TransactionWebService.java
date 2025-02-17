package pro.bakoai.apipvittransaction.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.consts.Environment;
import pro.bakoai.apipvittransaction.consts.Message;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.core.utils.Const;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.*;
import pro.bakoai.apipvittransaction.entities.request.CollectionAirtelRequest;
import pro.bakoai.apipvittransaction.entities.request.UpdateVisaStatusRequest;
import pro.bakoai.apipvittransaction.entities.request.UpdateVisaStatusResponse;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.*;
import pro.bakoai.apipvittransaction.http.entities.CollectionResponse;
import pro.bakoai.apipvittransaction.http.entities.request.TransactionMoovRequest;
import pro.bakoai.apipvittransaction.http.entities.response.TransactionMoovResponse;
import pro.bakoai.apipvittransaction.http.services.AirtelService;
import pro.bakoai.apipvittransaction.http.services.MoovService;
import pro.bakoai.apipvittransaction.http.services.VisaService;
import pro.bakoai.apipvittransaction.mappers.TransactionMapper;
import pro.bakoai.apipvittransaction.mappers.TransactionUrlMapper;
import pro.bakoai.apipvittransaction.repositories.TransactionFinalRepository;
import pro.bakoai.apipvittransaction.repositories.TransactionRepository;
import pro.bakoai.apipvittransaction.repositories.TransactionUrlRepo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@Service
@Slf4j
@Transactional
@RequiredArgsConstructor
public class TransactionWebService {
    private final TransactionUrlRepo transactionUrlRepo;
    private final TransactionUrlMapper transactionUrlMapper;
    private final AccountOperationService accountOperationService;
    private final TransactionMapper transactionMapper;
    private final TransactionRepository transactionRepository;
    private final TransactionTestService transactionTestService;
    private final TransactionFinalRepository transactionFinalRepository;
    private final Helper helper;
    private final MoovService moovService;
    private final AirtelService airtelService;
    private final CallbackService callbackService;
    private final UrlService urlService;
    private final VisaService visaService;


    @Value("${application.transaction-url.base-path}")
    private String transactionUrlBasePath;

    @Value("${application.transaction-url.payment-path}")
    private String transactionUrlPaymentPath;

    @Value("${application.transaction-url.expiration-time}")
    private int transactionUrlExpirationTime;


    public TransactionUrl getEntityByUrlKey(String urlKey) {
        log.info("### TransactionWebService.findByUrlKey({})", urlKey);

        return transactionUrlRepo.findByUrlKey(urlKey)
                .orElseThrow(() -> new UnprocessableOperationException(ErrorEnum.TRANSACTION_NOT_FOUND));
    }

    public TransactionUrlResponse findByUrlKey(String urlKey) {
        log.info("### TransactionWebService.findByUrlKey({})", urlKey);

        Optional<TransactionUrl> transactionUrl = transactionUrlRepo.findByUrlKey(urlKey);

        if (transactionUrl.isPresent()) {

            if (transactionUrl.get().getOperator() != null) {
                if (transactionUrl.get().getOperator().equals(Operator.VISA_MASTERCARD)) {

                    return transactionUrlMapper.toTransactionUrlResponseForVisa(transactionUrl.get(), transactionUrl.get().getAmount(), transactionUrl.get().getIsUsed(), transactionUrl.get().getIsOpened());

                }
            }

            return transactionUrlMapper.toTransactionUrlResponse(transactionUrl.get(), transactionUrl.get().getIsUsed(), transactionUrl.get().getIsOpened());
        }

        Optional<Transaction> transaction = transactionRepository.findByUrlKey(urlKey);
        if (transaction.isPresent()) {
            return transactionUrlMapper.toTransactionUrlResponse(transaction.get(), transaction.get().getIsUsed(), transaction.get().getIsOpened());
        }

        Optional<TransactionTest> transactionTest = transactionTestService.findByUrlKey(urlKey);
        if (transactionTest.isPresent()) {
            return transactionUrlMapper.toTransactionUrlResponse(transactionTest.get(), transactionTest.get().getIsUsed(), transactionTest.get().getIsOpened());
        }

        throw new UnprocessableOperationException(ErrorEnum.TRANSACTION_NOT_FOUND);

    }

    public Optional<Transaction> findByReference(String reference) {
        log.info("### TransactionWebService.findByReference({})", reference);

        return transactionRepository.findByTransactionIdAndOperation(reference, TransactionOperation.PAYMENT);
    }


    public WebUrlResponse createWebTransaction(TransactionRequest request) {
        log.info("### TransactionWebService.createWebTransaction({})", request);

        AccountOperation account = accountOperationService.getOneByCode(request.getTransAccountOperation());

        if (request.getTransAmount() + account.getBalance() > account.getMaxBalance()) {
            log.error("### ERROR TransactionWebService.createWebTransaction() : Operation Account balance has been reached");
            throw new UnprocessableOperationException(ErrorEnum.OPERATION_ACCOUNT_BALANCE_REACHED);
        }

        Transaction transaction = transactionMapper.createTransaction(request, account.getCode(), account);

        Long nextSeqValue = transactionUrlRepo.findNextTransactionUrlRefSeq();
        String urlKey = Helper.generateUniqueTransUrlRef(account.getCode(), nextSeqValue);
        String encodedUrlKey = Helper.encodeBase64UrlSafe(urlKey);
        LocalDateTime expirationDate = LocalDateTime.now().plusMinutes(transactionUrlExpirationTime);
        String operatorReferenceId = Helper.generateOperatorReferenceId(transaction, nextSeqValue);

        String failedRedirectionUrl = urlService.getUrlValue(transaction.getFailedRedirectionUrlCode());
        String redirectionUrl = urlService.getUrlValue(transaction.getRedirectionUrlCode());
        transaction.setOperatorTransactionId(operatorReferenceId);

        TransactionUrl transactionUrl = transactionUrlMapper.toTransactionUrl(transaction, failedRedirectionUrl, redirectionUrl, account);
        transactionUrl.setUrlKey(encodedUrlKey);
        transactionUrl.setExpiresAt(expirationDate);
        transactionUrl.setIsUsed(Boolean.FALSE);
        transactionUrl.setIsOpened(Boolean.FALSE);

        if (request.getTransService().equals(pro.bakoai.apipvittransaction.enums.Service.VISA_MASTERCARD)) {
            Double fees = BigDecimal.valueOf(helper.calculateFees(transaction, account))
                    .setScale(2, RoundingMode.HALF_UP)
                    .doubleValue();

            transactionUrl.setFees(fees);
        }

        transactionUrlRepo.save(transactionUrl);

        return WebUrlResponse.builder()
                .url(transactionUrlBasePath + encodedUrlKey + transactionUrlPaymentPath)
                .merchantReferenceId(transactionUrl.getTransactionId())
                .status(TransactionStatus.SUCCESS)
                .statusCode(200)
                .build();
    }

    public Transaction toTransaction(TransactionUrl transactionUrl) {
        return transactionUrlMapper.toTransaction(transactionUrl);
    }


    public Object validateWebTransaction(String urlKey, String customerAccountNumber, String operatorCode) {
        log.info("### TransactionWebService.validateTransactionLink({})", urlKey);

        AbstractTransaction transaction = null;

        Optional<TransactionTest> transactionTest = Optional.empty();
        Optional<Transaction> transactionUrl = transactionRepository.findByUrlKey(urlKey);


        if (transactionUrl.isPresent()) transaction = transactionUrl.get();
        else {
            transactionTest = transactionTestService.findByUrlKey(urlKey);
            if (transactionTest.isPresent()) transaction = transactionTest.get();
        }

        Operator operator = null;

        if (customerAccountNumber != null)
            operator = Helper.getGabonRightOperator(customerAccountNumber);

        if (operatorCode != null) operator = Operator.valueOf(operatorCode);

        if (transactionUrl.isEmpty() && transactionTest.isEmpty()) {
            throw new UnprocessableOperationException(ErrorEnum.TRANSACTION_NOT_FOUND);
        }

        if (transaction.getExpiresAt().isBefore(LocalDateTime.now()))
            throw new UnprocessableOperationException(ErrorEnum.TRANSACTION_EXPIRED);
        if (transaction.getIsUsed())
            throw new UnprocessableOperationException(ErrorEnum.TRANSACTION_LINK_USED);

        transaction.setIsUsed(Boolean.TRUE);

        return validateTransactionUrl(transaction, customerAccountNumber, operator);
    }

    public void usedLink(String urlKey, boolean isOpened) {
        log.info("### TransactionWebService.usedLink({})", urlKey);

        Optional<Transaction> transaction = transactionRepository.findByUrlKey(urlKey);
        Optional<TransactionTest> transactionTest = transactionTestService.findByUrlKey(urlKey);

        if (transaction.isEmpty() && transactionTest.isEmpty()) {
            throw new UnprocessableOperationException(ErrorEnum.TRANSACTION_NOT_FOUND);
        }

        if (isOpened) {
            if (transaction.isPresent()) {
                Transaction trans = transaction.get();
                trans.setIsOpened(Boolean.TRUE);
                transactionRepository.save(trans);
            } else {
                TransactionTest trans = transactionTest.get();
                trans.setIsOpened(Boolean.TRUE);
                transactionTestService.save(trans);
            }
        }

        if (!isOpened) {
            if (transaction.isPresent()) {
                Transaction trans = transaction.get();
                trans.setIsUsed(Boolean.TRUE);
                transactionRepository.save(trans);
            } else {
                TransactionTest trans = transactionTest.get();
                trans.setIsUsed(Boolean.TRUE);
                transactionTestService.save(trans);
            }
        }

    }

    public Object validateTransactionUrl(AbstractTransaction transaction, String customerAccountNumber, Operator operator) {
        log.info("### TransactionWebService.validateTransactionUrl({})", transaction);

        AccountOperation accountOperation = accountOperationService.getOneByCode(transaction.getOperationAccount());

        if (operator != null) transaction.setOperator(operator);

        if (customerAccountNumber != null) transaction.setMsisdn(customerAccountNumber);


        Double fees = Helper.calculateRoundedFees(helper.calculateFees(transaction, accountOperation));
        Double opFees = Helper.calculateRoundedFees(helper.calculateOperatorFees(transaction));


        TransactionAmounts transactionAmounts = Helper.getTransactionAmount(transaction, fees, opFees);


        transaction.setFees(fees);
        transaction.setOpFees(opFees);
        transaction.setAccountOperation(accountOperation);
        transaction.setAmountReversed(transactionAmounts.getAmountToReversed());
        transaction.setAmountSentToOperator(transactionAmounts.getAmountSentToOperator());

//        Helper.checkAccountBalance(transaction, accountOperation, fees, opFees, accountOperation.getBalance(), entityManager);
        Helper.checkMinAmount(transaction.getAmountSentToOperator(), helper.getMinAmount(transaction.getOperator()));

        if (accountOperation.getEnvironment().equals(Environment.TEST)) {

            TransactionTest transactionTest = transactionTestService.toTransactionTest(transaction, accountOperation);

            TransactionTest saved = transactionTestService.makeTransactionTest(transactionTest, transactionAmounts.getAmountToReversed(), null);

            if (transaction instanceof TransactionUrl transactionUrl) {
                transactionUrlRepo.delete(transactionUrl);
            }

            CompletableFuture<CallbackResponse> callbackFeature = callbackService.sendTestCallback(transactionTest);

            callbackFeature.thenAccept(callbackResponse -> {
                saved.setMerchantResponseCode(callbackResponse == null ? 0 : callbackResponse.getResponseCode());
                handleTransactionCompletion(saved, accountOperation);
            });

            updateAccountBalance(saved, saved.getStatus());

            return transactionTestService.toResponse(saved);
        } else {

            if (transaction.getOperator().equals(Operator.AIRTEL_MONEY)) {
                return validateAirtelTransactionUrl(transaction, transactionAmounts.getAmountToReversed());
            }

            if (transaction.getOperator().equals(Operator.MOOV_MONEY)) {
                return validateMoovTransactionUrl(transaction, transactionAmounts.getAmountToReversed(), transaction.getOpCharge());

            }

        }

        throw new UnprocessableOperationException(ErrorEnum.OPERATOR_FEATURE_NOT_IMPLEMENTED);

    }

    private Object validateMoovTransactionUrl(AbstractTransaction transactionUrl, Double finalAmount, TransactionCharge charge) {
        log.info("### TransactionWebService.validateMoovTransactionUrl({})", transactionUrl);

        TransactionMoovRequest transactionMoovRequest = transactionMapper.toMoovTransactionRequest(transactionUrl, finalAmount, charge);

        String phoneNumber = Helper.normalizeGabonPhoneNumber(transactionUrl.getMsisdn());
        log.info("Phone number normalized: {}", phoneNumber);

        transactionMoovRequest.setCustomerPhoneNumber(phoneNumber);
        transactionMoovRequest.setCurrency(Const.XAF_CURRENCY);

        TransactionMoovResponse response = moovService.createTransaction(transactionMoovRequest);
        String message = String.format(Message.PAYMENT_PENDING, transactionUrl.getTransactionId());

        return transactionMapper.toTransactionResponse(response, transactionUrl.getOperator(), transactionUrl.getOperationAccount(), transactionUrl.getTransactionId(), transactionUrl.getOperatorTransactionId(), message, transactionUrl.getOperation(), response.getCode() == 200 ? 200 : 400);
    }

    public FeesResponse getFees(String urlKey, String operatorCode) {
        log.info("### TransactionWebService.getFees({}, {})", urlKey, operatorCode);


        AccountOperation accountOperation = null;

        Optional<TransactionUrl> transactionUrl = transactionUrlRepo.findByUrlKey(urlKey);
        Operator operator = Operator.valueOf(operatorCode);

        if (transactionUrl.isPresent()) {
            accountOperation = accountOperationService.getOneByCode(transactionUrl.get().getOperationAccount());
            Double fees = helper.calculateFees(transactionUrl.get(), accountOperation, operator);
            return transactionUrlMapper.toFeesResponse(transactionUrl.get().getAmount(), fees);
        }

        Optional<Transaction> transaction = transactionRepository.findByUrlKey(urlKey);
        if (transaction.isPresent()) {
            accountOperation = accountOperationService.getOneByCode(transaction.get().getOperationAccount());
            Double fees = helper.calculateFees(transaction.get(), accountOperation, operator);
            return transactionUrlMapper.toFeesResponse(transaction.get().getAmount(), fees);
        }

        Optional<TransactionTest> transactionTest = transactionTestService.findByUrlKey(urlKey);

        if (transactionTest.isPresent()) {
            accountOperation = accountOperationService.getOneByCode(transactionTest.get().getOperationAccount());
            Double fees = helper.calculateFees(transactionTest.get(), accountOperation, operator);
            return transactionUrlMapper.toFeesResponse(transactionTest.get().getAmount(), fees);
        }

        throw new UnprocessableOperationException(ErrorEnum.TRANSACTION_NOT_FOUND);
    }


    private Object validateAirtelTransactionUrl(AbstractTransaction transactionUrl, Double amount) {
        log.info("### TransactionWebService.validateAirtelTransactionUrl({})", transactionUrl);


        CollectionAirtelRequest request = transactionUrlMapper.toCollectionAirtelRequest(transactionUrl, amount);


        CollectionResponse response = airtelService.collection(request, transactionUrl.getCountry(), transactionUrl.getCurrency());

        return transactionMapper.toTransactionResponse(response, transactionUrl.getOperationAccount(), response.getReferenceId(), transactionUrl.getOperatorTransactionId(), transactionUrl.getOperator(), TransactionOperation.PAYMENT, response.getStatus().getIsSuccess() ? 200 : 400);
    }

    public void deleteTransactionUrl(TransactionUrl transactionUrl) {
        log.info("### TransactionWebService.deleteTransactionUrl({})", transactionUrl);

        transactionUrlRepo.delete(transactionUrl);
    }

    public void updateAccountBalance(AbstractTransaction transaction, TransactionStatus status) {

        updateAccountBalance(transaction, status, accountOperationService);

    }

    public void updateBalanceFromVisaTransaction(AbstractTransaction transaction, TransactionStatus status) {
        if (status.equals(TransactionStatus.SUCCESS)) {
            Sens sens = null;
            Double finalAmount = 0.0;

            if (transaction.getOperation().equals(TransactionOperation.PAYMENT)) {
                sens = Sens.CREDIT;
            } else if (transaction.getOperation().equals(TransactionOperation.GIVE_CHANGE)) {
                sens = Sens.DEBIT;
            }

            accountOperationService.updateBalance(transaction.getOperationAccount(), transaction.getAmount(), sens);
        }
    }

    public static void updateAccountBalance(AbstractTransaction transaction, TransactionStatus status, AccountOperationService accountOperationService) {
        if (status.equals(TransactionStatus.SUCCESS)) {
            Sens sens = null;

            if (transaction.getOperation().equals(TransactionOperation.PAYMENT)) {
                sens = Sens.CREDIT;
            } else if (transaction.getOperation().equals(TransactionOperation.GIVE_CHANGE)) {
                sens = Sens.DEBIT;
            }

            accountOperationService.updateBalance(transaction.getOperationAccount(), transaction.getAmountReversed(), sens);
        }
    }

    public UpdateVisaStatusResponse updateStatusVisaTransaction(UpdateVisaStatusRequest request) {
        log.info("### TransactionWebService.updateStatusVisaTransaction({})", request);

        StatusResponse response = visaService.getVisaStatus(request.getReferenceOperator());

        AbstractTransaction transaction;

        Optional<Transaction> transactionEvent = transactionRepository.findByOperatorTransactionId(request.getReference());

        if (transactionEvent.isPresent()) {
            transaction = transactionEvent.get();
            saveFinalTransaction(transaction, response.getStatus(), request.getReferenceOperator());
            transactionRepository.delete(transactionEvent.get());
        } else {
            Optional<TransactionTest> transactionTest = transactionTestService.findByReference(request.getReference());

            if (transactionTest.isPresent()) {
                transaction = transactionTest.get();
            } else {
                throw new UnprocessableOperationException(ErrorEnum.TRANSACTION_NOT_FOUND);
            }
        }

        switch (response.getStatus()) {
            case "SUCCESSFUL":
                updateBalanceFromVisaTransaction(transaction, TransactionStatus.SUCCESS);
                break;
            case "FAILED", "CANCELED":
                updateBalanceFromVisaTransaction(transaction, TransactionStatus.FAILED);
                break;
            default:
                updateBalanceFromVisaTransaction(transaction, TransactionStatus.AMBIGUOUS);
        }

        String url = transaction.getStatus().equals(TransactionStatus.SUCCESS) ? transaction.getRedirectionUrl() : transaction.getFailedRedirectionUrl();

        return UpdateVisaStatusResponse.builder()
                .url(url)
                .build();
    }

    private void saveFinalTransaction(AbstractTransaction transaction, String status, String visaRef) {
        TransactionStatus finalStatus = Helper.getStatusFromVisaResponseStatus(status);

        transaction.setStatus(finalStatus);
        transaction.setVisaReference(visaRef);
        TransactionFinal transactionFinal = transactionMapper.toTransactionFinal(Optional.of(transaction));
        transactionFinalRepository.save(transactionFinal);
    }

    public void initiateTransaction(String urlKey) {
        log.info("#### TransactionWebService.initiateTransaction({})", urlKey);

        Optional<TransactionUrl> transactionUrl = transactionUrlRepo.findByUrlKey(urlKey);

        if (transactionUrl.isPresent()) {
            if (transactionUrl.get().getAccountOperation().getEnvironment().equals(Environment.TEST)) {
                TransactionTest transactionTest = transactionUrlMapper.toTransactionTest(transactionUrl.get());
                transactionTestService.save(transactionTest);
            } else {
                Transaction transaction = transactionUrlMapper.toTransaction(transactionUrl.get());
                transactionRepository.save(transaction);
            }

            transactionUrlRepo.delete(transactionUrl.get());
        }
    }

    private void handleTransactionCompletion(TransactionTest saved, AccountOperation accountOperation) {
        String sms = Helper.getTransactionTestMessage(saved, accountOperation);

        saved.setSms(sms);
        transactionTestService.update(saved);

    }

    public void requestStatusVisaForPendingTransaction() {
        log.info("### TransactionWebService.requestStatusVisaForPendingTransaction()");

        List<Transaction> transactions = transactionRepository.findAllByStatusAndOperator(TransactionStatus.PENDING, Operator.VISA_MASTERCARD);

        transactions.forEach(transaction -> {
            if (transaction.getVisaReference() == null) {
                return;
            }

            StatusResponse response = visaService.getVisaStatus(transaction.getVisaReference());
            TransactionStatus finalStatus = Helper.getStatusFromVisaResponseStatus(response.getStatus());
            transaction.setStatus(finalStatus);

            transactionFinalRepository.save(transactionMapper.toTransactionFinal(transaction));
            transactionRepository.delete(transaction);
        });
    }


}
