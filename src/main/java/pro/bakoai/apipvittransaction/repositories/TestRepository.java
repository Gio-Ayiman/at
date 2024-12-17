package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pro.bakoai.apipvittransaction.entities.Test;

import java.util.Optional;
@Repository
public interface TestRepository extends JpaRepository<Test, Long> {
    Optional<Test> findByTypeTransactionId(Long id);
}
