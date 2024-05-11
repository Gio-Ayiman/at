package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pro.bakoai.apipvittransaction.entities.FeeSchedule;

import java.util.List;

public interface FeeScheduleRepository extends JpaRepository<FeeSchedule, Long> {
    List<FeeSchedule> findAllByOperatorCodeAndTypeTransactionCodeAndOperationAccountId(String operatorCode, String typeTransactionCode, Long operationAccountId);
    List<FeeSchedule> findAllByOperatorCodeAndTypeTransactionCode(String operatorCode, String typeTransactionCode);
}
