package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pro.bakoai.apipvittransaction.entities.RepatriationOperation;

import java.util.Optional;
@Repository
public interface RepatriationOperationRepo extends JpaRepository<RepatriationOperation, Long> {
    Optional<RepatriationOperation> findByCode(String code);
}
