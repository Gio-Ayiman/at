package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pro.bakoai.apipvittransaction.entities.RepatriationAccount;
@Repository
public interface RepatriationAccountRepository extends JpaRepository<RepatriationAccount, Long> {
}
