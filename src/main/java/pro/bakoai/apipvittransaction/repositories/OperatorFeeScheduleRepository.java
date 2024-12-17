package pro.bakoai.apipvittransaction.repositories;

import org.springframework.stereotype.Repository;
import pro.bakoai.apipvittransaction.entities.OperatorFeeSchedule;

import java.util.List;
@Repository
public interface OperatorFeeScheduleRepository extends FeeScheduleRepository<OperatorFeeSchedule>{
    List<OperatorFeeSchedule> findAllByOperatorCodeAndTypeTransactionCode(String operatorCode, String typeTransactionCode);
}
