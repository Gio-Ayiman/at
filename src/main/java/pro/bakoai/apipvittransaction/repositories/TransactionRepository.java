package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pro.bakoai.apipvittransaction.entities.Transaction;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;

import java.util.List;
import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    Optional<Transaction> findByTransactionId(String transactionId);

    Optional<Transaction> findByTransactionIdAndAccountOperation_Merchant_IdAndOperation(String transactionId, Long merchantId, TransactionOperation operation);

    Optional<Transaction> findByOperatorTransactionId(String transactionRef);

    @Query(value = "select nextval('transaction_ref_seq')", nativeQuery = true)
    Long findNextTransactionRefSeq();

    Optional<Transaction> findByUrlKey(String url);

    Optional<Transaction> findByTransactionIdAndOperation(String referenceId, TransactionOperation operation);

    List<Transaction> findAllByStatusAndOperator(TransactionStatus transactionStatus, Operator operator);
}
