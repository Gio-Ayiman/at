package pro.bakoai.apipvittransaction.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.consts.Message;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.entities.*;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
import pro.bakoai.apipvittransaction.mappers.TransactionTestMapper;
import pro.bakoai.apipvittransaction.repositories.TransactionTestRepository;

import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class TransactionTestService {
    private final TransactionTestRepository transactionTestRepository;
    private final TransactionTestMapper transactionTestMapper;
    private final TypeTransactionService typeTransactionService;
    private final TestService testService;

    @Value("${application.transaction-test.failed-amount}")
    private Double transactionTestFailedAmount;

    public TransactionInstantResponse save(AbstractTransaction transaction) {
        log.info("### TransactionTestService.save({})", transaction);

        TransactionTest transTest = transactionTestMapper.toTransactionTest(transaction);
        TransactionTest saved = transactionTestRepository.save(transTest);

        return toResponse(saved);
    }

    public TransactionTest toTransactionTest(AbstractTransaction transaction) {
        log.info("### TransactionTestService.toTransactionTest({})", transaction);

        return transactionTestMapper.toTransactionTest(transaction);
    }

    public TransactionTest persist(AbstractTransaction transaction) {
        log.info("### TransactionTestService.save({})", transaction);

        TransactionTest transTest = transactionTestMapper.toTransactionTest(transaction);

        return transactionTestRepository.save(transTest);
    }

    public TransactionTest makeTransactionTest(AbstractTransaction transaction, Double finalAmount, Integer callbackCode) {
        boolean isFailed = finalAmount > transactionTestFailedAmount;
        int code = 200;

        transaction.setStatus(!isFailed ? TransactionStatus.SUCCESS : TransactionStatus.FAILED);


        if (isFailed) code = ErrorEnum.OPERATION_ACCOUNT_INSUFFICIENT_BALANCE.getCode();

        if (transaction instanceof  TransactionTest transactionTest) {
            log.info("### Voila transaction {}", transactionTest);
            transactionTest.setResponseCode(code);
            transactionTest.setMerchantResponseCode(callbackCode);
        }

        log.info("### TransactionTestService.makeTransactionTest({})", transaction);


        return persist(transaction);
    }

    public TransactionInstantResponse toResponse(TransactionTest transactionTest) {
        log.info("### TransactionTestService.toResponse({})", transactionTest);

        return TransactionInstantResponse.builder()
                .status(transactionTest.getStatus())
                .message(String.format(Message.PAYMENT_PENDING, transactionTest.getTransactionId()))
                .referenceId(transactionTest.getTransactionId())
                .operationAccount(transactionTest.getOperationAccount())
                .operator(transactionTest.getOperator())
                .build();
    }

    public Optional<TransactionTest> findByTransactionId(String transactionId) {
        log.info("### TransactionTestService.findByTransactionId({})", transactionId);

        return transactionTestRepository.findByTransactionId(transactionId);
    }

    public Optional<TransactionTest> findByReference(String transactionId) {
        log.info("### TransactionTestService.findByTransactionId({})", transactionId);

        Optional<TransactionTest> transactionTest = transactionTestRepository.findByTransactionId(transactionId);
        if (transactionTest.isPresent()) return transactionTest;

        return transactionTestRepository.findByOperatorTransactionId(transactionId);
    }

    public Optional<TransactionTest> findByUrlKey(String urlKey) {
        log.info("### TransactionTestService.findByUrlKey({})", urlKey);

        return transactionTestRepository.findByUrlKey(urlKey);
    }

    public void updateStatus(String transactionId, TransactionStatus status) {
        log.info("### TransactionTestService.updateStatus({})", status);

        TransactionTest transactionTest = getEntity(transactionId);
        transactionTest.setStatus(status);

        transactionTestRepository.save(transactionTest);
    }

    public TransactionTest getEntity(String transactionId) {
        log.info("### TransactionTestService.getEntity({})", transactionId);

        return transactionTestRepository.findByTransactionId(transactionId).orElseThrow(() -> new UnprocessableOperationException(ErrorEnum.ENTITY_NOT_FOUND));
    }

    public Optional<TransactionTest> findByOperationTransactionId(String operationTransactionId) {
        log.info("### TransactionTestService.findByOperationTransactionId({})", operationTransactionId);

        return transactionTestRepository.findByOperatorTransactionId(operationTransactionId);
    }

    public void updateMerchantCallbackResponseCode(TransactionTest transactionTest, int responseCode) {
        log.info("### TransactionTestService.updateMerchantCallbackResponseCode({})", responseCode);

        transactionTest.setMerchantResponseCode(responseCode);

        transactionTestRepository.save(transactionTest);
    }

    public void update(TransactionTest saved) {
        log.info("### TransactionTestService.update({})", saved);

        transactionTestRepository.save(saved);
    }
}
