package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pro.bakoai.apipvittransaction.entities.TransactionUrl;

import java.util.Optional;

public interface TransactionUrlRepo extends JpaRepository<TransactionUrl, Long> {
    @Query(value = "select nextval('transaction_url_ref_seq')", nativeQuery = true)
    Long findNextTransactionUrlRefSeq();

    Optional<TransactionUrl> findByUrlKey(String urlKey);
}
