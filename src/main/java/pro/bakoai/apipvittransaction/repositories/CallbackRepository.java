package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pro.bakoai.apipvittransaction.entities.Callback;

public interface CallbackRepository extends JpaRepository<Callback, Long> {
}
