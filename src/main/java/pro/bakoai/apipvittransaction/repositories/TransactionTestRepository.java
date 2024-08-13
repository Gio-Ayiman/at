package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pro.bakoai.apipvittransaction.entities.TransactionTest;

import java.util.Optional;

public interface TransactionTestRepository extends JpaRepository<TransactionTest, Long> {
    Optional<TransactionTest> findByOperatorTransactionId(String operationTransactionId);

    Optional<TransactionTest> findByTransactionId(String transactionId);

    Optional<TransactionTest> findByUrlKey(String urlKey);
}
