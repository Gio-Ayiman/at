package pro.bakoai.apipvittransaction.repositories;

import pro.bakoai.apipvittransaction.entities.PVitFeeSchedule;

import java.util.List;

public interface PvitFeeScheduleRepository extends FeeScheduleRepository<PVitFeeSchedule> {
    List<PVitFeeSchedule> findAllByOperatorCodeAndTypeTransactionCodeAndOperationAccountId(String operatorCode, String typeTransactionCode, Long operationAccountId);
}
