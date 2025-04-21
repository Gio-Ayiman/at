package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pro.bakoai.apipvittransaction.entities.OperatorTypeTransaction;

@Repository
public interface OperatorTypeTransactionRepository extends JpaRepository<OperatorTypeTransaction, Long> {
}
