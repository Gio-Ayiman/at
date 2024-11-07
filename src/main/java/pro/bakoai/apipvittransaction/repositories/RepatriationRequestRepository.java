package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pro.bakoai.apipvittransaction.entities.RepatriationRequest;

import java.util.Optional;
@Repository
public interface RepatriationRequestRepository extends JpaRepository<RepatriationRequest, Long> {
    Optional<RepatriationRequest> findByReference(String reference);

    @Query(value = "select nextval('repatriation_ref_seq')", nativeQuery = true)
    Long findNextRepatriationRefSeq();
}
