package pro.bakoai.apipvittransaction.repositories;

import pro.bakoai.apipvittransaction.entities.OperatorFeeSchedule;

import java.util.List;

public interface OperatorFeeScheduleRepository extends FeeScheduleRepository<OperatorFeeSchedule>{
    List<OperatorFeeSchedule> findAllByOperatorCodeAndTypeTransactionCode(String operatorCode, String typeTransactionCode);
}
