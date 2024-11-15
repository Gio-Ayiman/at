package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pro.bakoai.apipvittransaction.entities.RepatriationTransaction;

import java.time.LocalDateTime;
import java.util.List;
@Repository
public interface RepatriationTransactionRepository extends JpaRepository<RepatriationTransaction, Long> {
    List<RepatriationTransaction> findByAccount_IdAndTransactionDateBetween(Long id, LocalDateTime startOfDay, LocalDateTime now);

    List<RepatriationTransaction> findByRepatriationRequestReference(String reference);
}
