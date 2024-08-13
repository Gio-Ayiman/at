package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pro.bakoai.apipvittransaction.entities.Callback;

public interface CallbackRepository extends JpaRepository<Callback, Long> {
    String FIND_BY_TRANSACTION_ID = "SELECT * FROM CALLBACK WHERE TRANSACTION_ID = ?1";
}
