package pro.bakoai.apipvittransaction.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.Transaction;
import pro.bakoai.apipvittransaction.entities.TransactionRequest;
import pro.bakoai.apipvittransaction.entities.TransactionUrl;
import pro.bakoai.apipvittransaction.entities.WebUrlResponse;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
import pro.bakoai.apipvittransaction.mappers.TransactionUrlMapper;
import pro.bakoai.apipvittransaction.repositories.TransactionUrlRepo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionWebServiceV2 {
    private final TransactionUrlMapper transactionUrlMapper;
    private final TransactionUrlRepo transactionUrlRepo;

    @Value("${application.transaction-url.base-path}")
    private String transactionUrlBasePath;

    @Value("${application.transaction-url.payment-path}")
    private String transactionUrlPaymentPath;

    @Value("${application.transaction-url.expiration-time}")
    private int transactionUrlExpirationTime;

    public Object processTransaction(Transaction transaction, String failedRedirectionUrl, String redirectionUrl, Long nextSeqValue, Double visaFees) {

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
}
