package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pro.bakoai.apipvittransaction.entities.RepatriationTransaction;

import java.time.LocalDateTime;
import java.util.List;

public interface RepatriationTransactionRepository extends JpaRepository<RepatriationTransaction, Long> {
    List<RepatriationTransaction> findAllByDone(boolean done);

    List<RepatriationTransaction> findByAccount_IdAndTransactionDateBetween(Long id, LocalDateTime startOfDay, LocalDateTime now);

    List<RepatriationTransaction> repatriationRequestReference(String reference);
}
