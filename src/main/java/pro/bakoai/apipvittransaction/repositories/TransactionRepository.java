package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pro.bakoai.apipvittransaction.entities.Transaction;

import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    Optional<Transaction> findByTransactionId(String transactionId);
    Optional<Transaction> findByTransactionIdAndAccountOperation_Merchant_Id(String transactionId, Long merchantId);

    Optional<Transaction> findByOperatorTransactionId(String transactionRef);

    @Query(value = "select nextval('transaction_ref_seq')", nativeQuery = true)
    Long findNextTransactionRefSeq();

    Optional<Transaction> findByUrlKey(String url);
}
