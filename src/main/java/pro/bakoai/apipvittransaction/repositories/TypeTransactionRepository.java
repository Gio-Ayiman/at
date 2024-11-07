package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pro.bakoai.apipvittransaction.entities.TypeTransaction;

import java.util.Optional;
@Repository
public interface TypeTransactionRepository extends JpaRepository<TypeTransaction, Long> {
    Optional<TypeTransaction> findByName(String name);
}
