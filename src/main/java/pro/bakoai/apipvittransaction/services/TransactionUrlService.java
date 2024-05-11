package pro.bakoai.apipvittransaction.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.core.utils.Const;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.AccountOperation;
import pro.bakoai.apipvittransaction.entities.Transaction;
import pro.bakoai.apipvittransaction.entities.TransactionUrl;
import pro.bakoai.apipvittransaction.entities.TransactionUrlResponse;
import pro.bakoai.apipvittransaction.mappers.TransactionUrlMapper;
import pro.bakoai.apipvittransaction.repositories.TransactionUrlRepo;

import java.time.LocalDateTime;

@Service
@Slf4j
@Transactional
@RequiredArgsConstructor
public class TransactionUrlService {
    private final TransactionUrlRepo transactionUrlRepo;
    private final TransactionUrlMapper transactionUrlMapper;

    @Value("${application.transaction-url.base-path}")
    private String transactionUrlBasePath;

    @Value("${application.transaction-url.payment-path}")
    private String transactionUrlPaymentPath;

    @Value("${application.transaction-url.expiration-time}")
    private int transactionUrlExpirationTime;

    public TransactionUrl getEntityByUrlKey(String urlKey) {
        log.info("### TransactionUrlService.findByUrlKey({})", urlKey);

        return transactionUrlRepo.findByUrlKey(urlKey)
                .orElseThrow(() -> new UnprocessableOperationException(ErrorEnum.TRANSACTION_NOT_FOUND));
    }

    public TransactionUrlResponse findByUrlKey(String urlKey) {
        log.info("### TransactionUrlService.findByUrlKey({})", urlKey);

        TransactionUrl transactionUrl = getEntityByUrlKey(urlKey);

        return transactionUrlMapper.toTransactionUrlResponse(transactionUrl);
    }


    public String createRestLinkTransaction(Transaction transaction, AccountOperation account, Double fees) {
        log.info("### TransactionUrlService.createRestLinkTransaction({})", transaction);

        Long nextSeqValue = transactionUrlRepo.findNextTransactionUrlRefSeq();
        String urlKey = Helper.generateUniqueTransUrlRef(account.getCode(), nextSeqValue);
        String encodedUrlKey = Helper.encodeBase64UrlSafe(urlKey);
        LocalDateTime expirationDate = LocalDateTime.now().plusMinutes(transactionUrlExpirationTime);

        TransactionUrl transactionUrl = transactionUrlMapper.toTransactionUrl(transaction);
        transactionUrl.setUrlKey(encodedUrlKey);
        transactionUrl.setExpiresAt(expirationDate);
        transactionUrl.setFees(fees);

        TransactionUrl saved = transactionUrlRepo.save(transactionUrl);

        return transactionUrlBasePath + saved.getUrlKey() + transactionUrlPaymentPath;
    }

    public Transaction toTransaction(TransactionUrl transactionUrl) {
        return transactionUrlMapper.toTransaction(transactionUrl);
    }


    public TransactionUrl validateTransactionLink(String urlKey, String customerAccountNumber) {
        log.info("### TransactionUrlService.validateTransactionLink({})", urlKey);

        TransactionUrl transactionUrl = getEntityByUrlKey(urlKey);

        if (transactionUrl.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new UnprocessableOperationException(ErrorEnum.TRANSACTION_EXPIRED);
        }

        return transactionUrl;
    }

    public void deleteTransactionUrl(TransactionUrl transactionUrl) {
        log.info("### TransactionUrlService.deleteTransactionUrl({})", transactionUrl);

        transactionUrlRepo.delete(transactionUrl);
    }

}
