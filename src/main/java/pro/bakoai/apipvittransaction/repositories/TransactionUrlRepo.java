package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pro.bakoai.apipvittransaction.entities.TransactionUrl;

import javax.swing.text.html.Option;
import java.util.Optional;
@Repository
public interface TransactionUrlRepo extends JpaRepository<TransactionUrl, Long> {
    @Query(value = "select nextval('transaction_url_ref_seq')", nativeQuery = true)
    Long findNextTransactionUrlRefSeq();

    Optional<TransactionUrl> findByUrlKey(String urlKey);

    Optional<TransactionUrl> findByTransactionId(String reference);
    Optional<TransactionUrl> findByOperatorTransactionId(String reference);
}
