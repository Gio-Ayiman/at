package pro.bakoai.apipvittransaction.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.AbstractTransaction;
import pro.bakoai.apipvittransaction.entities.Transaction;
import pro.bakoai.apipvittransaction.entities.TransactionFinal;
import pro.bakoai.apipvittransaction.enums.Sens;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
import pro.bakoai.apipvittransaction.http.services.AirtelService;
import pro.bakoai.apipvittransaction.http.services.MoovService;
import pro.bakoai.apipvittransaction.http.services.VisaService;
import pro.bakoai.apipvittransaction.mappers.TransactionMapper;
import pro.bakoai.apipvittransaction.repositories.TransactionFinalRepository;
import pro.bakoai.apipvittransaction.repositories.TransactionRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class StatusService {
    private final AirtelService airtelService;
    private final MoovService moovService;
    private final VisaService visaService;
    private final Helper helper;
    private final TransactionRepository transactionRepository;
    private final AccountOperationService accountOperationService;
    private final TransactionFinalRepository transactionFinalRepository;
    private final TransactionMapper transactionMapper;

    public void refreshStatus(String operatorTransactionId) {
        log.info("### TransactionService.refreshStatus({})", operatorTransactionId);

        Optional<Transaction> transaction = transactionRepository.findByOperatorTransactionId(operatorTransactionId);
        transaction.ifPresent(value -> proceedStatus(value, getStatusFromOperatorStatus(value)));
    }


    public void cronRefreshStatus() {
        log.info("#### StatusService.cronGetStatus() ##########");

        List<Transaction> transactions = transactionRepository.findPendingTransactionsOlderThanTenMinutes(TransactionStatus.PENDING, LocalDateTime.now().minusMinutes(10));

        transactions.forEach(transaction ->
            proceedStatus(transaction, getStatusFromOperatorStatus(transaction)));
    }


    private String getStatusFromOperatorStatus(AbstractTransaction transaction) {
        switch (transaction.getOperator()) {
            case AIRTEL_MONEY -> {
                return airtelService
                        .getAirtelStatus(transaction.getOperatorTransactionId(), transaction.getCountry(), transaction.getCurrency(), transaction.getOperation())
                        .getStatus()
                        .name();
            }
            case MOOV_MONEY -> {
                return moovService
                        .getStatus(transaction.getOperatorTransactionId(), Helper.generateUniqueRequestReference(helper.getNextValTransactionSeq()))
                        .getStatus();
            }
            case VISA_MASTERCARD -> {
                return visaService.getVisaStatus(transaction.getVisaReference()).getStatus();
            }

            default -> {
                return null;
            }
        }
    }

    private void updateBalanceFromTransaction(AbstractTransaction transaction, TransactionStatus status) {
        if (status.equals(TransactionStatus.SUCCESS)) {
            Sens sens = null;

            if (transaction.getOperation().equals(TransactionOperation.PAYMENT)) {
                sens = Sens.CREDIT;
            } else if (transaction.getOperation().equals(TransactionOperation.GIVE_CHANGE)) {
                sens = Sens.DEBIT;
            }

            accountOperationService.updateBalance(transaction.getOperationAccount(), transaction.getAmountReversed(), sens);
        }
    }

    private void proceedStatus(Transaction transaction, String status) {
        transaction.setStatus(TransactionStatus.valueOf(status));

        TransactionFinal transactionFinal = transactionMapper.toTransactionFinal(transaction);
        transactionFinalRepository.save(transactionFinal);
        transactionRepository.delete(transaction);
        updateBalanceFromTransaction(transactionFinal, TransactionStatus.valueOf(status));
    }
}
