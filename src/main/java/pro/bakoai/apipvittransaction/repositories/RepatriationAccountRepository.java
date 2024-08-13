package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pro.bakoai.apipvittransaction.entities.RepatriationAccount;

public interface RepatriationAccountRepository extends JpaRepository<RepatriationAccount, Long> {
}
