package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pro.bakoai.apipvittransaction.entities.RepatriationFeeSchedules;

public interface RepatriationFeeSchedulesRepo extends JpaRepository<RepatriationFeeSchedules, Long> {
}
