package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;
import pro.bakoai.apipvittransaction.entities.FeeSchedule;
import pro.bakoai.apipvittransaction.entities.PVitFeeSchedule;
import pro.bakoai.apipvittransaction.enums.Operator;

import java.util.List;
@NoRepositoryBean
public interface FeeScheduleRepository<T extends FeeSchedule> extends JpaRepository<T, Long> {
    List<T> findAllByOperatorCode(String operatorCode);
    List<T> findAllByOperatorCodeAndTypeTransactionCode(String operatorCode, String typeTransactionCode);
//    List<T> findAllByOperatorCodeAndTypeTransactionCodeAndOperationAccountId(String operatorCode, String typeTransactionCode, Long operationAccountId);

}
