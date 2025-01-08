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
import pro.bakoai.apipvittransaction.entities.*;
import pro.bakoai.apipvittransaction.enums.Sens;
import pro.bakoai.apipvittransaction.enums.SequenceName;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
import pro.bakoai.apipvittransaction.repositories.TransactionFinalRepository;
import pro.bakoai.apipvittransaction.repositories.TransactionRepository;
import pro.bakoai.apipvittransaction.repositories.TransactionTestRepository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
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
    private final TransactionTestRepository transactionTestRepository;
    private final TransactionFinalRepository transactionFinalRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void resetSequences() {
        log.info("### CronService.resetSequences() ####");

        for (SequenceName sequenceName : SequenceName.values()) {
            Helper.resetSequence(entityManager, sequenceName, 1L);
        }
    }


    /*@Transactional
    public void updateAccountBalance(int limit) {
        log.debug("CronService.updateAccountBalance");
        Pageable pageable = PageRequest.of(0, limit);

        List<Transaction> transactions = transactionRepository.findByStatusAndCheckedSorted(TransactionStatus.SUCCESS, false, pageable);

        Map<TransactionOperation, List<Transaction>> groupedTransactions = transactions.stream()
                .collect(Collectors.groupingBy(Transaction::getOperation));

        groupedTransactions.forEach((operation, transactionList) -> {
            if (operation == TransactionOperation.GIVE_CHANGE || operation == TransactionOperation.PAYMENT) {

                Map<AccountOperation, List<Transaction>> groupByAccountOperation =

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
    }*/


    public void proceedUpdate(AccountOperation accountOperation, Double amount, Sens sens, boolean isMerchantFinalTransaction, String transactionIds, TransactionOperation operation) {
        log.debug("CronService.proceedUpdate({}, {}, {}, {})", accountOperation.getCode(), amount, sens, isMerchantFinalTransaction);
        Helper.writeBalanceLog("[" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")) + "] BALANCE BEFORE " + accountOperation.getCode() + " " + accountOperation.getBalance());
        String logContent = Helper.formatBalanceLogContent(accountOperation.getCode(), transactionIds, amount, sens, operation);
        Helper.writeBalanceLog(logContent);
        AccountOperation account = balanceService.updateBalance(accountOperation.getCode(), amount, sens, isMerchantFinalTransaction);
        Helper.writeBalanceLog("[" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")) + "] BALANCE AFTER " + account.getCode() + " " + account.getBalance());

    }

    @Transactional
    public void updateAllAccountBalancesWithRepatriations(int limit) {
        Pageable pageable = PageRequest.of(0, limit);

        // Récupérer toutes les transactions normales non vérifiées
        List<Transaction> transactions = transactionRepository.findByStatusAndCheckedSorted(TransactionStatus.SUCCESS, false, pageable);

        // Regrouper par compte et type pour les transactions normales
        Map<AccountOperation, Map<TransactionOperation, List<Transaction>>> groupedTransactions =
                transactions.stream()
                        .collect(Collectors.groupingBy(
                                Transaction::getAccountOperation,
                                Collectors.groupingBy(Transaction::getOperation)
                        ));

        // Traiter les transactions normales
        groupedTransactions.forEach((accountOperation, operationMap) -> {
            operationMap.forEach((operation, transactionList) -> {
                processNormalTransactions(accountOperation, operation, transactionList);
            });
        });

        // Sauvegarder les transactions normales mises à jour
        transactionRepository.saveAll(transactions);

        // Récupérer les transactions de rapatriement non vérifiées
        List<RepatriationTransaction> repatriations = repatriationService.getAllUncheckedRepatriation(pageable);

        // Regrouper par compte pour les rapatriements
        Map<String, List<RepatriationTransaction>> groupedRepatriations =
                repatriations.stream()
                        .collect(Collectors.groupingBy(RepatriationTransaction::getAccountOperationCode));

        // Traiter les rapatriements
        groupedRepatriations.forEach((account, repatriationList) -> {
            AccountOperation accountOperation = repatriationService.getAccountOperation(account);
            processRepatriationTransactions(accountOperation, repatriationList);
        });

        // Sauvegarder les transactions de rapatriement mises à jour
        repatriationService.saveAll(repatriations);
    }

    @Transactional
    public void updateAccountTestBalances(int limit) {
        Pageable pageable = PageRequest.of(0, limit);

        List<TransactionTest> transactions = transactionTestRepository.findByStatusAndCheckedSorted(TransactionStatus.SUCCESS, false, pageable);
        Map<AccountOperation, Map<TransactionOperation, List<TransactionTest>>> groupedTransactions =
                transactions.stream()
                        .collect(Collectors.groupingBy(
                                TransactionTest::getAccountOperation,
                                Collectors.groupingBy(TransactionTest::getOperation)
                        ));


        groupedTransactions.forEach((accountOperation, operationMap) -> {
            operationMap.forEach((operation, transactionList) -> {
                Double totalAmount = transactionList.stream()
                        .mapToDouble(TransactionTest::getAmountReversed)
                        .sum();

                Sens sens = operation == TransactionOperation.PAYMENT ? Sens.CREDIT : Sens.DEBIT;
                balanceService.updateBalance(accountOperation.getCode(), totalAmount, sens, false);
                transactionList.forEach(transaction -> transaction.setChecked(true));
                transactionTestRepository.saveAll(transactionList);
            });
        });


    }


    private void processNormalTransactions(AccountOperation accountOperation, TransactionOperation operation, List<Transaction> transactionList) {
        // Calculer le total des montants
        double totalAmount = transactionList.stream()
                .mapToDouble(Transaction::getAmountReversed)
                .sum();

        // Collecter les IDs des transactions affectées
        String transactionIds = transactionList.stream()
                .map(Transaction::getOperatorTransactionId)
                .collect(Collectors.joining(", "));

        // Déterminer le sens (crédit ou débit)
        Sens sens = operation == TransactionOperation.PAYMENT ? Sens.CREDIT : Sens.DEBIT;


        // Appeler proceedUpdate pour mettre à jour le solde
        proceedUpdate(accountOperation, totalAmount, sens, false, transactionIds, operation);

        // Marquer les transactions comme vérifiées
        transactionList.forEach(transaction -> transaction.setChecked(true));
    }


    private void processRepatriationTransactions(AccountOperation accountOperation, List<RepatriationTransaction> repatriationList) {
        // Calculer le total des montants
        double totalAmount = repatriationList.stream()
                .mapToDouble(RepatriationTransaction::getAmount)
                .sum();

        // Collecter les IDs des transactions affectées
        String transactionIds = repatriationList.stream()
                .map(RepatriationTransaction::getRepatriationTransactionId)
                .collect(Collectors.joining(", "));

        // Appeler proceedUpdate pour débiter le compte
        proceedUpdate(accountOperation, totalAmount, Sens.DEBIT, false, transactionIds, TransactionOperation.GIVE_CHANGE);

        // Marquer les transactions comme vérifiées
        repatriationList.forEach(repatriation -> repatriation.setChecked(true));
    }


    public void checkFailedTransaction(int limit, int hoursAgo) {
        log.debug("### CronService.checkFailedTransaction()");

        Pageable pageable = PageRequest.of(0, limit);

        LocalDateTime hours = LocalDateTime.now().minusHours(hoursAgo);
        List<Transaction> transactions = transactionRepository.findAllByStatus(TransactionStatus.FAILED, hours, pageable);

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

    public void updateRealOperatorTransactionId(int limit) {
        log.debug("### CronService.updateRealOperatorTransactionId({})", limit);

        Pageable pageable = PageRequest.of(0, limit);

        List<TransactionFinal> transactions = transactionFinalRepository.findAllByRealOperatorTransactionIdIsNull(pageable);

        List<TransactionFinal> transactionsToUpdate = new ArrayList<>();

        transactions.forEach(transaction -> {
            String realOperatorId = statusService.getRealOperatorTransactionId(transaction);
            transaction.setRealOperatorTransactionId(realOperatorId);
            transactionsToUpdate.add(transaction);
        });

        transactionFinalRepository.saveAll(transactionsToUpdate);
    }
}
