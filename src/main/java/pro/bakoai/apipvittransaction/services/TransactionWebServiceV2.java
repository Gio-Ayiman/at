package pro.bakoai.apipvittransaction.services;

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
import pro.bakoai.apipvittransaction.entities.*;
import pro.bakoai.apipvittransaction.entities.request.CollectionAirtelRequest;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
import pro.bakoai.apipvittransaction.event.MerchantCallbackTestEvent;
import pro.bakoai.apipvittransaction.http.entities.CollectionResponse;
import pro.bakoai.apipvittransaction.http.entities.TransactionVisaRequest;
import pro.bakoai.apipvittransaction.http.entities.TransactionVisaResponse;
import pro.bakoai.apipvittransaction.http.entities.request.TransactionMoovRequest;
import pro.bakoai.apipvittransaction.http.entities.response.TransactionMoovResponse;
import pro.bakoai.apipvittransaction.http.services.AirtelService;
import pro.bakoai.apipvittransaction.http.services.MoovService;
import pro.bakoai.apipvittransaction.http.services.VisaService;
import pro.bakoai.apipvittransaction.mappers.TransactionMapper;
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
    private final TransactionMapper transactionMapper;
    private final MoovService moovService;
    private final AirtelService airtelService;
    private final VisaService visaService;

    @Value("${application.transaction-url.base-path}")
    private String transactionUrlBasePath;

    @Value("${application.transaction-url.payment-path}")
    private String transactionUrlPaymentPath;

    @Value("${application.transaction-url.expiration-time}")
    private int transactionUrlExpirationTime;

    public Object processWebTransaction(Transaction transaction, String failedRedirectionUrl, String redirectionUrl, Long nextSeqValue, boolean isTest) {
        String urlKey = Helper.generateUniqueTransUrlRef(transaction.getAccountOperation().getCode(), nextSeqValue);
        String encodedUrlKey = Helper.encodeBase64UrlSafe(urlKey);
        LocalDateTime expirationDate = LocalDateTime.now().plusMinutes(transactionUrlExpirationTime);
        TransactionUrl transactionUrl = transactionUrlMapper.toTransactionUrl(transaction, failedRedirectionUrl, redirectionUrl);
        transactionUrl.setUrlKey(encodedUrlKey);
        transactionUrl.setExpiresAt(expirationDate);
        transactionUrl.setIsUsed(Boolean.FALSE);
        transactionUrl.setIsOpened(Boolean.FALSE);

        String url = transactionUrlBasePath + encodedUrlKey + transactionUrlPaymentPath;

        if (isTest) {
            boolean isFailed = transaction.getAmountReversed() > transactionTestFailedAmount;
            url = "https://mypvit.pro";
            transactionUrl.setStatus(!isFailed ? TransactionStatus.SUCCESS : TransactionStatus.FAILED);
            transactionUrl.setUrlKey(url);

            int code = 200;
            if (isFailed) code = ErrorEnum.OPERATION_ACCOUNT_INSUFFICIENT_BALANCE.getCode();
            transactionUrl.setResponseCode(code);

            TransactionTest transactionTest = transactionUrlMapper.toTransactionTest(transactionUrl);
            TransactionTest saved = transactionTestRepository.save(transactionTest);
            if (saved.getOperation().equals(TransactionOperation.PAYMENT) || saved.getOperation().equals(TransactionOperation.PHYSICAL_PAYMENT)) publishSendCallback(saved);

            return WebUrlResponse.builder()
                    .url(url)
                    .statusCode(isFailed ? 400 : 200)
                    .status(isFailed ? TransactionStatus.FAILED : TransactionStatus.SUCCESS)
                    .merchantReferenceId(transactionUrl.getTransactionId())
                    .build();
        }

        if (transaction.getService().equals(pro.bakoai.apipvittransaction.enums.Service.VISA_MASTERCARD)) {
            TransactionVisaRequest request = transactionMapper.toTransactionVisa(transactionUrl);
            TransactionVisaResponse response = visaService.makeTransactionVisa(request);
            transactionUrl.setVisaUrl(response.getPaymentLink());
            transactionUrl.setRealOperatorTransactionId(response.getOperatorReference());
            transactionUrl.setVisaReference(response.getReference());
        }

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


    public Object validateTransactionUrl(Transaction transaction) {
        log.info("### TransactionWebService.validateTransactionUrl({})", transaction);

        if (transaction.getOperator().equals(Operator.AIRTEL_MONEY)) {
            return validateAirtelTransactionUrl(transaction);
        }

        if (transaction.getOperator().equals(Operator.MOOV_MONEY)) {
            return validateMoovTransactionUrl(transaction);

        }

        throw new UnprocessableOperationException(ErrorEnum.OPERATOR_FEATURE_NOT_IMPLEMENTED);

    }

    private Object validateAirtelTransactionUrl(Transaction transaction) {
        log.info("### TransactionWebServiceV2.validateAirtelTransactionUrl({})", transaction);
        CollectionAirtelRequest request = transactionMapper.toCollectionAirtelRequest(transaction);

        CollectionResponse response = airtelService.collection(request, transaction.getCountry(), transaction.getCurrency());
        return transactionMapper.toTransactionResponse(response, transaction.getOperationAccount(), transaction.getTransactionId(), transaction.getOperatorTransactionId(), transaction.getOperator(), TransactionOperation.PAYMENT, 200);
    }

    private void publishSendCallback(TransactionTest transactionTest) {
        applicationEventPublisher.publishEvent(new MerchantCallbackTestEvent(this, transactionTest));
    }

    private Object validateMoovTransactionUrl(AbstractTransaction transactionUrl) {
        log.info("### TransactionWebServiceV2.validateMoovTransactionUrl({})", transactionUrl);

        TransactionMoovRequest transactionMoovRequest = transactionMapper.toMoovTransactionRequest(transactionUrl);

        String phoneNumber = Helper.normalizeGabonPhoneNumber(transactionUrl.getMsisdn());
        log.info("Phone number normalized: {}", phoneNumber);

        transactionMoovRequest.setCustomerPhoneNumber(phoneNumber);
        transactionMoovRequest.setCurrency(Const.XAF_CURRENCY);

        TransactionMoovResponse response = moovService.createTransaction(transactionMoovRequest);
        String message = String.format(Message.PAYMENT_PENDING, transactionUrl.getTransactionId());

        return transactionMapper.toTransactionResponse(response, transactionUrl.getOperator(), transactionUrl.getOperationAccount(), transactionUrl.getTransactionId(), transactionUrl.getOperatorTransactionId(), message, transactionUrl.getOperation(), response.getCode() == 200 ? 200 : 400);
    }
}
