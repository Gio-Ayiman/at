package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pro.bakoai.apipvittransaction.entities.TransactionTest;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;

import java.util.Optional;

@Repository
public interface TransactionTestRepository extends JpaRepository<TransactionTest, Long> {
    Optional<TransactionTest> findByOperatorTransactionId(String operationTransactionId);

    Optional<TransactionTest> findByTransactionId(String transactionId);

    Optional<TransactionTest> findByUrlKey(String urlKey);

    Optional<TransactionTest> findByTransactionIdAndAccountOperation_Merchant_IdAndOperation(String transactionId, Long merchantId, TransactionOperation operation);

    Optional<TransactionTest> findByTransactionIdAndOperation(String referenceId, TransactionOperation operation);
}
