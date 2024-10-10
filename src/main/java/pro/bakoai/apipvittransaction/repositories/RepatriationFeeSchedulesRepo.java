package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pro.bakoai.apipvittransaction.entities.RepatriationFeeSchedules;
import pro.bakoai.apipvittransaction.entities.request.RepatriationAccountType;

import java.util.List;

public interface RepatriationFeeSchedulesRepo extends JpaRepository<RepatriationFeeSchedules, Long> {
    List<RepatriationFeeSchedules> findAllByRepatriationAccountTypeId(Long repatriationAccountType);
}
