package pro.bakoai.apipvittransaction.repositories;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Pageable;
import pro.bakoai.apipvittransaction.entities.TransactionFinal;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class TransactionFinalRepositoryTest {
    @Autowired
    private TransactionFinalRepository transactionFinalRepository;


    @Test
    void findByTransactionId() {
    }

    @Test
    void findByTransactionIdAndAccountOperationMerchantIdAndOperation() {
    }

    @Test
    void findAllByCreatedAtBetween() {
    }

    @Test
    void findByTransactionIdAndOperation() {
    }

    @Test
    void findByTransactionIdAndOperationAndAccountOperationCode() {
    }

    @Test
    void findAllByRepatriationIsDone() {
    }

    @Test
    void findAllByRepatriationIsDoneAndStatus() {
    }

    @Test
    void findByOperatorTransactionId() {
    }

    @Test
    void findAllByRealOperatorTransactionIdIsNull() {
    }

    @Test
    void findAllByOperatorAndCommissionChecked() {
    }

    @Test
    void findAllByOperatorAndCommissionCheckedAndTransactionDateBetween() {
    }

    @Test
    void findAllByOperatorAndCommissionCheckedAndOperationAndTransactionDateBetween() {
        LocalDateTime transactionDate = LocalDateTime.now().minusDays(1);

        List<TransactionFinal> transactions = List.of(
                TransactionFinal.builder()
                        .amount(1000.00)
                        .fees(100.0)
                        .operator(Operator.AIRTEL_MONEY)
                        .operation(TransactionOperation.GIVE_CHANGE)
                        .commissionChecked(false)
                        .transactionDate(transactionDate)
                        .build(),
                TransactionFinal.builder()
                        .amount(1000.00)
                        .fees(150.0)
                        .operator(Operator.AIRTEL_MONEY)
                        .operation(TransactionOperation.GIVE_CHANGE)
                        .commissionChecked(false)
                        .transactionDate(transactionDate)
                        .build(),
                TransactionFinal.builder()
                        .amount(1000.00)
                        .fees(150.0)
                        .operator(Operator.AIRTEL_MONEY)
                        .operation(TransactionOperation.GIVE_CHANGE)
                        .commissionChecked(true)
                        .transactionDate(transactionDate)
                        .build(),
                TransactionFinal.builder()
                        .amount(1000.00)
                        .fees(100.0)
                        .operator(Operator.AIRTEL_MONEY)
                        .operation(TransactionOperation.PAYMENT)
                        .commissionChecked(true)
                        .transactionDate(transactionDate)
                        .build()
        );

        transactionFinalRepository.saveAll(transactions);

        List<TransactionFinal> results = transactionFinalRepository
                .findAllByOperatorAndCommissionCheckedAndOperationAndTransactionDateBetween(
                        Operator.AIRTEL_MONEY,
                        false,
                        TransactionOperation.GIVE_CHANGE,
                        LocalDateTime.now().minusDays(3),
                        LocalDateTime.now(),
                        Pageable.unpaged()
                );

        assertEquals(2, results.size());

    }
}