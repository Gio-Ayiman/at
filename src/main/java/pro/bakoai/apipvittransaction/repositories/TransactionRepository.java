package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pro.bakoai.apipvittransaction.entities.Transaction;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    Optional<Transaction> findByReferenceIdAndOperationAccount(String referenceId, String operationAccount);
    Optional<Transaction> findByReferenceId(String referenceId);
    List<Transaction> findAllByOperationAccount(String operationId);
    List<Transaction> findAllByOperationAccountAndStatus(String operationAccount, TransactionStatus status);
    List<Transaction> findAllByCreatedAtBetween(LocalDateTime start, LocalDateTime end);
    @Query(value = "select nextval('transaction_ref_seq')", nativeQuery = true)
    Long findNextTransactionRefSeq();
}
