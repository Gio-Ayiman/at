package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pro.bakoai.apipvittransaction.entities.RepatriationInternalFees;

@Repository
public interface RepatriationInternalFeesRepository extends JpaRepository<RepatriationInternalFees, Long> {
}
