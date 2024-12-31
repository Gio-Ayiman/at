package pro.bakoai.apipvittransaction.services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.AccountOperation;
import pro.bakoai.apipvittransaction.entities.Transaction;
import pro.bakoai.apipvittransaction.enums.Sens;
import pro.bakoai.apipvittransaction.enums.SequenceName;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
import pro.bakoai.apipvittransaction.repositories.TransactionRepository;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CronService {

    private final TransactionRepository transactionRepository;
    private final BalanceService balanceService;

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void resetSequences() {
        log.info("### CronService.resetSequences() ####");

        for (SequenceName sequenceName : SequenceName.values()) {
            Helper.resetSequence(entityManager, sequenceName, 1L);
        }
    }

    @Transactional
    public void updateAccountBalance() {
        log.debug("CronService.updateAccountBalance");

        List<Transaction> transactions = transactionRepository.findAllByStatusAndChecked(TransactionStatus.SUCCESS, false);

        transactions.forEach(transaction -> {
            proceedUpdate(
                    transaction.getAccountOperation(),
                    transaction.getAmountReversed(),
                    transaction.getOperation().equals(TransactionOperation.GIVE_CHANGE) ? Sens.DEBIT : Sens.CREDIT,
                    transaction.isMerchantFinalTransaction()
            );

            transaction.setChecked(true);
            transactionRepository.save(transaction);
        });
    }


    public void proceedUpdate(AccountOperation accountOperation, Double amount, Sens sens, boolean isMerchantFinalTransaction) {
        log.debug("CronService.proceedUpdate({}, {}, {}, {})", accountOperation.getCode(), amount, sens, isMerchantFinalTransaction);
        balanceService.updateBalance(accountOperation, amount, sens, isMerchantFinalTransaction);
    }
}
