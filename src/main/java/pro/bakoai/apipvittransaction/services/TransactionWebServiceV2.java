package pro.bakoai.apipvittransaction.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.*;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
import pro.bakoai.apipvittransaction.event.MerchantCallbackTestEvent;
import pro.bakoai.apipvittransaction.mappers.TransactionUrlMapper;
import pro.bakoai.apipvittransaction.repositories.TransactionRepository;
import pro.bakoai.apipvittransaction.repositories.TransactionTestRepository;
import pro.bakoai.apipvittransaction.repositories.TransactionUrlRepo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionWebServiceV2 {
    @Value("${application.transaction-test.failed-amount}")
    private Double transactionTestFailedAmount;
    private final TransactionUrlMapper transactionUrlMapper;
    private final TransactionUrlRepo transactionUrlRepo;
    private final TransactionRepository transactionRepository;
    private final TransactionTestRepository transactionTestRepository;
    private final UrlService urlService;
    private final ApplicationEventPublisher applicationEventPublisher;

    @Value("${application.transaction-url.base-path}")
    private String transactionUrlBasePath;

    @Value("${application.transaction-url.payment-path}")
    private String transactionUrlPaymentPath;

    @Value("${application.transaction-url.expiration-time}")
    private int transactionUrlExpirationTime;

    public Object processWebTransaction(Transaction transaction, String failedRedirectionUrl, String redirectionUrl, Long nextSeqValue, Double visaFees, boolean isTest) {
        String urlKey = Helper.generateUniqueTransUrlRef(transaction.getAccountOperation().getCode(), nextSeqValue);
        String encodedUrlKey = Helper.encodeBase64UrlSafe(urlKey);
        LocalDateTime expirationDate = LocalDateTime.now().plusMinutes(transactionUrlExpirationTime);
        TransactionUrl transactionUrl = transactionUrlMapper.toTransactionUrl(transaction, failedRedirectionUrl, redirectionUrl);
        transactionUrl.setUrlKey(encodedUrlKey);
        transactionUrl.setExpiresAt(expirationDate);
        transactionUrl.setIsUsed(Boolean.FALSE);
        transactionUrl.setIsOpened(Boolean.FALSE);

        if (transaction.getService().equals(pro.bakoai.apipvittransaction.enums.Service.VISA_MASTERCARD)) {
            Double fees = BigDecimal.valueOf(visaFees)
                    .setScale(2, RoundingMode.HALF_UP)
                    .doubleValue();

            transactionUrl.setFees(fees);
        }

        String url = transactionUrlBasePath + encodedUrlKey + transactionUrlPaymentPath;

        if (isTest) {
            boolean isFailed = transaction.getAmountReversed() > transactionTestFailedAmount;
            url = isFailed ? failedRedirectionUrl : redirectionUrl;
            transactionUrl.setStatus(!isFailed ? TransactionStatus.SUCCESS : TransactionStatus.FAILED);
            transactionUrl.setUrlKey(url);

            int code = 200;
            if (isFailed) code = ErrorEnum.OPERATION_ACCOUNT_INSUFFICIENT_BALANCE.getCode();
            transactionUrl.setResponseCode(code);

            TransactionTest transactionTest = transactionUrlMapper.toTransactionTest(transactionUrl);
            TransactionTest saved = transactionTestRepository.save(transactionTest);
            if (saved.getOperation().equals(TransactionOperation.PAYMENT)) publishSendCallback(saved);
        }

        if (!isTest)
            transactionUrlRepo.save(transactionUrl);

        return WebUrlResponse.builder()
                .url(url)
                .merchantReferenceId(transactionUrl.getTransactionId())
                .status(TransactionStatus.SUCCESS)
                .statusCode(200)
                .build();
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

        Optional<TransactionTest> transactionTest = transactionTestRepository.findByUrlKey(urlKey);
        if (transactionTest.isPresent()) {
            return transactionUrlMapper.toTransactionUrlResponse(transactionTest.get(), transactionTest.get().getIsUsed(), transactionTest.get().getIsOpened());
        }

        throw new UnprocessableOperationException(ErrorEnum.TRANSACTION_NOT_FOUND);

    }

    public void initiateTransactionUrl(String urlKey) {
        log.info("#### TransactionWebService.initiateTransaction({})", urlKey);

        Optional<TransactionUrl> transactionUrl = transactionUrlRepo.findByUrlKey(urlKey);

        if (transactionUrl.isPresent()) {
            Transaction transaction = transactionUrlMapper.toTransaction(transactionUrl.get());
            transactionRepository.save(transaction);
        }
    }


    public Object validateTransactionUrl(AbstractTransaction transaction) {
        log.info("### TransactionWebService.validateTransactionUrl({})", transaction);

        AccountOperation accountOperation = transaction.getAccountOperation();


/*
//        Helper.checkAccountBalance(transaction, accountOperation, fees, opFees);


        if (transaction.getOperator().equals(Operator.AIRTEL_MONEY)) {
            return validateAirtelTransactionUrl(transaction, transactionAmounts.getAmountToReversed());
        }

        if (transaction.getOperator().equals(Operator.MOOV_MONEY)) {
            return validateMoovTransactionUrl(transaction, transactionAmounts.getAmountToReversed(), transaction.getOpCharge());

        }*/


        throw new UnprocessableOperationException(ErrorEnum.OPERATOR_FEATURE_NOT_IMPLEMENTED);

    }

    private void publishSendCallback(TransactionTest transactionTest) {
        applicationEventPublisher.publishEvent(new MerchantCallbackTestEvent(this, transactionTest));
    }
}
