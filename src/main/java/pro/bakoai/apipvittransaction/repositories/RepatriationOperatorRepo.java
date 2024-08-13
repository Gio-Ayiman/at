package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pro.bakoai.apipvittransaction.entities.RepatriationOperator;

import java.util.Optional;

public interface RepatriationOperatorRepo extends JpaRepository<RepatriationOperator, Long> {
    Optional<RepatriationOperator> findByName(String name);
}
