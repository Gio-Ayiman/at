package pro.bakoai.apipvittransaction.services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.AccountOperation;
import pro.bakoai.apipvittransaction.entities.RepatriationTransaction;
import pro.bakoai.apipvittransaction.entities.Transaction;
import pro.bakoai.apipvittransaction.enums.Sens;
import pro.bakoai.apipvittransaction.enums.SequenceName;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
import pro.bakoai.apipvittransaction.repositories.TransactionRepository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class CronService {

    private final TransactionRepository transactionRepository;
    private final BalanceService balanceService;
    private final StatusService statusService;
    private final RepatriationService repatriationService;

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
    public void updateAccountBalance(int limit) {
        log.debug("CronService.updateAccountBalance");
        Pageable pageable = PageRequest.of(0, limit);

        List<Transaction> transactions = transactionRepository.findByStatusAndCheckedSorted(TransactionStatus.SUCCESS, false, pageable);

        Map<TransactionOperation, List<Transaction>> groupedTransactions = transactions.stream()
                .collect(Collectors.groupingBy(Transaction::getOperation));

        groupedTransactions.forEach((operation, transactionList) -> {
            if (operation == TransactionOperation.GIVE_CHANGE || operation == TransactionOperation.PAYMENT) {
                double totalAmount = transactionList.stream().mapToDouble(Transaction::getAmountReversed).sum();
                String transactionIds = transactionList.stream()
                        .map(Transaction::getOperatorTransactionId)
                        .collect(Collectors.joining(", "));

                Sens sens = operation.equals(TransactionOperation.GIVE_CHANGE) ? Sens.DEBIT : Sens.CREDIT;

                AccountOperation accountOperation = transactionList.get(0).getAccountOperation();
                boolean isMerchantFinalTransaction = transactionList.stream().anyMatch(Transaction::isMerchantFinalTransaction);

                proceedUpdate(accountOperation, totalAmount, sens, isMerchantFinalTransaction, transactionIds, operation);

                transactionList.forEach(transaction -> transaction.setChecked(true));
                transactionRepository.saveAll(transactionList);
            }
        });

        List<RepatriationTransaction> repatriationTransactions = repatriationService.getAllUncheckedRepatriation(pageable);

        Map<String, List<RepatriationTransaction>> groupedByAccounts = repatriationTransactions.stream()
                        .collect(Collectors.groupingBy(RepatriationTransaction::getAccountOperationCode));

        groupedByAccounts.forEach((account, repatriations) ->  {
            AccountOperation accountOperation = repatriationService.getAccountOperation(account);
            double totalAmount = repatriations.stream().mapToDouble(RepatriationTransaction::getAmount).sum();
            String transactionIds = repatriations.stream()
                    .map(RepatriationTransaction::getRepatriationTransactionId)
                    .collect(Collectors.joining(", "));

            proceedUpdate(accountOperation, totalAmount, Sens.DEBIT, false, transactionIds, TransactionOperation.GIVE_CHANGE);
            repatriations.forEach(repatriationTransaction -> repatriationTransaction.setChecked(true));
            repatriationService.saveAll(repatriations);
        });
    }


    public void proceedUpdate(AccountOperation accountOperation, Double amount, Sens sens, boolean isMerchantFinalTransaction, String transactionIds, TransactionOperation operation) {
        log.debug("CronService.proceedUpdate({}, {}, {}, {})", accountOperation.getCode(), amount, sens, isMerchantFinalTransaction);
        Helper.writeBalanceLog("[" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")) + "] BALANCE BEFORE " + accountOperation.getCode() + " " + accountOperation.getBalance());
        String logContent = Helper.formatBalanceLogContent(accountOperation.getCode(), transactionIds, amount, sens, operation);
        Helper.writeBalanceLog(logContent);
        AccountOperation account = balanceService.updateBalance(accountOperation.getCode(), amount, sens, isMerchantFinalTransaction);
        Helper.writeBalanceLog("[" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")) + "] BALANCE AFTER " + account.getCode() + " " + account.getBalance());

    }

    public void checkFailedTransaction(int limit) {
        log.debug("### CronService.checkFailedTransaction()");

        Pageable pageable = PageRequest.of(0, limit);

        List<Transaction> transactions = transactionRepository.findAllByStatus(TransactionStatus.FAILED, pageable);

        transactions.forEach(transaction -> {
            TransactionStatus status = statusService.getStatus(transaction);

            if (status.equals(TransactionStatus.FAILED)) {
                transaction.setChecked(true);
                transactionRepository.save(transaction);
            }
        });
    }

    public void processWaitingRepatriation(int limit) {
        log.debug("### CronService.processWaitingRepatriation({})", limit);

        Pageable pageable = PageRequest.of(0, limit);
        repatriationService.processWaitingRepatriation(pageable);
    }
}
