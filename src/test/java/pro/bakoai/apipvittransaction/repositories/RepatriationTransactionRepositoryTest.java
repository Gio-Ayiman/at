package pro.bakoai.apipvittransaction.repositories;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import pro.bakoai.apipvittransaction.entities.AccountOperation;
import pro.bakoai.apipvittransaction.entities.RepatriationAccount;
import pro.bakoai.apipvittransaction.entities.RepatriationTransaction;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class RepatriationTransactionRepositoryTest {

    @Autowired
    RepatriationTransactionRepository repatriationTransactionRepository;
    @Autowired
    RepatriationAccountRepository repatriationAccountRepository;

    @Test
    void findByAccount_IdAndTransactionDateBetween() {
        RepatriationAccount repatriationAccount = repatriationAccountRepository.findById(1L).orElseThrow();

        LocalDateTime startOfDay = LocalDateTime.now().minusDays(7).toLocalDate().atStartOfDay();
        LocalDateTime now = LocalDateTime.now();

        List<RepatriationTransaction> transactions = repatriationTransactionRepository
                .findByAccount_IdAndTransactionDateBetween(repatriationAccount.getId(), startOfDay, now);

        List<RepatriationTransaction> dailyTransactions = repatriationTransactionRepository
                .findByAccount_IdAndTransactionDateBetween(repatriationAccount.getId(), startOfDay, now);

        double totalDailyRepatriation = dailyTransactions.stream()
                .mapToDouble(RepatriationTransaction::getAmount)
                .sum();

        assertEquals(450.0, totalDailyRepatriation);

        assertEquals(3, transactions.size());
    }
}