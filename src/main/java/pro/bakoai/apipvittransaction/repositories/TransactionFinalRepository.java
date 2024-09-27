package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pro.bakoai.apipvittransaction.entities.Transaction;
import pro.bakoai.apipvittransaction.entities.TransactionFinal;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface TransactionFinalRepository extends JpaRepository<TransactionFinal, Long> {
    Optional<TransactionFinal> findByTransactionId(String transactionId);

    Optional<TransactionFinal> findByTransactionIdAndAccountOperation_Merchant_Id(String transactionId, Long merchantId);

    List<TransactionFinal> findAllByCreatedAtBetween(LocalDateTime start, LocalDateTime end);

}
