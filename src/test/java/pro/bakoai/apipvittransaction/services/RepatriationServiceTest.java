package pro.bakoai.apipvittransaction.services;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import pro.bakoai.apipvittransaction.entities.AccountOperation;
import pro.bakoai.apipvittransaction.entities.RepatriationAccount;
import pro.bakoai.apipvittransaction.repositories.AccountOperationRepository;
import pro.bakoai.apipvittransaction.repositories.RepatriationAccountRepository;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class RepatriationServiceTest {

    @Autowired
    private RepatriationService repatriationService;

    @Autowired
    private RepatriationAccountRepository repatriationAccountRepository;

    @Test
    public void testCanRepatriate_UnderDailyLimit_ShouldReturnFalse() {
        // Given
        RepatriationAccount repatriationAccount = repatriationAccountRepository.findById(1L).orElseThrow();
        double transactionAmount = 100.0;  // Montant de transaction

        // When
        boolean canRepatriate = repatriationService.canRepatriate(repatriationAccount, transactionAmount);


        // Then
        assertFalse(canRepatriate, "Le rapatriement devrait être autorisé si sous la limite quotidienne");
    }


}