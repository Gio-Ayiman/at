package pro.bakoai.apipvittransaction.repositories;

import org.springframework.stereotype.Repository;
import pro.bakoai.apipvittransaction.entities.PVitFeeSchedule;

import java.util.List;
@Repository
public interface PvitFeeScheduleRepository extends FeeScheduleRepository<PVitFeeSchedule> {
    List<PVitFeeSchedule> findAllByOperatorCodeAndTypeTransactionCodeAndOperationAccountId(String operatorCode, String typeTransactionCode, Long operationAccountId);

    List<PVitFeeSchedule> findAllByOperatorId(Long id);

    List<PVitFeeSchedule> findAllByOperatorCodeAndTypeTransactionCodeAndOperationAccountIdIsNull(String operatorName, String transactionType);
}
