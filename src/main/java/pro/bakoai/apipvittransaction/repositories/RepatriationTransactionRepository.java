package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pro.bakoai.apipvittransaction.entities.RepatriationTransaction;

import java.util.List;

public interface RepatriationTransactionRepository extends JpaRepository<RepatriationTransaction, Long> {
    List<RepatriationTransaction> findAllByDone(boolean done);
}
