package pro.bakoai.apipvittransaction.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.*;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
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
    private final TransactionUrlMapper transactionUrlMapper;
    private final TransactionUrlRepo transactionUrlRepo;
    private final TransactionRepository transactionRepository;
    private final TransactionTestRepository transactionTestRepository;

    @Value("${application.transaction-url.base-path}")
    private String transactionUrlBasePath;

    @Value("${application.transaction-url.payment-path}")
    private String transactionUrlPaymentPath;

    @Value("${application.transaction-url.expiration-time}")
    private int transactionUrlExpirationTime;

    public Object processWebTransaction(Transaction transaction, String failedRedirectionUrl, String redirectionUrl, Long nextSeqValue, Double visaFees) {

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

        transactionUrlRepo.save(transactionUrl);

        return WebUrlResponse.builder()
                .url(transactionUrlBasePath + encodedUrlKey + transactionUrlPaymentPath)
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
}
