package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pro.bakoai.apipvittransaction.entities.AccountOperation;

import java.util.Optional;

@Repository
public interface AccountOperationRepository extends JpaRepository<AccountOperation, Long> {
    Optional<AccountOperation> findByCode(String code);

    Optional<AccountOperation> findByRepatriationAccount_Id(Long id);
}
