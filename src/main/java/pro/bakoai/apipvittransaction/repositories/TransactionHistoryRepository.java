package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pro.bakoai.apipvittransaction.entities.TransactionFinal;
import pro.bakoai.apipvittransaction.entities.TransactionHistory;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;

import java.util.List;
import java.util.Optional;

@Repository
public interface TransactionHistoryRepository extends JpaRepository<TransactionHistory, Long> {
    Optional<TransactionHistory> findByTransactionId(String transactionId);

    Optional<TransactionHistory> findByTransactionIdAndAccountOperation_Merchant_IdAndOperation(String transactionId, Long merchantId, TransactionOperation operation);

    Optional<TransactionHistory> findByTransactionIdAndOperation(String referenceId, TransactionOperation operation);
}
