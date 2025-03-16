package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pro.bakoai.apipvittransaction.entities.TypeTransaction;

import java.util.List;
import java.util.Optional;
@Repository
public interface TypeTransactionRepository extends JpaRepository<TypeTransaction, Long> {
    Optional<TypeTransaction> findByName(String name);

    @Query(value = "SELECT tt.* FROM type_transaction tt " +
            "JOIN operator_type_transaction ott ON ott.type_transaction_id = tt.id " +
            "JOIN operation_account_type_transaction oatt ON oatt.operator_type_transaction_id = ott.id " +
            "WHERE oatt.operation_account_id = :accountId ", nativeQuery = true)
    List<TypeTransaction> findTransactionsByOperationAccountId(@Param("accountId") Long accountId);
}
