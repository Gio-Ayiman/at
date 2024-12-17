package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pro.bakoai.apipvittransaction.entities.request.RepatriationAccountType;

import java.util.List;
@Repository
public interface RepatriationAccountTypeRepo extends JpaRepository<RepatriationAccountType, Long> {
    List<RepatriationAccountType> findAllByRepatriationOperatorId(Long repatriationOperatorId);
    List<RepatriationAccountType> findAllByRepatriationOperationId(Long repatriationOperatorId);
}
