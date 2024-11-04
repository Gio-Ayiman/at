package pro.bakoai.apipvittransaction.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.AbstractTransaction;
import pro.bakoai.apipvittransaction.entities.Transaction;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
import pro.bakoai.apipvittransaction.http.services.AirtelService;
import pro.bakoai.apipvittransaction.http.services.MoovService;
import pro.bakoai.apipvittransaction.http.services.VisaService;
import pro.bakoai.apipvittransaction.repositories.TransactionRepository;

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

    public void refreshStatus(String operatorTransactionId) {
        log.info("### TransactionService.refreshStatus({})", operatorTransactionId);

        Optional<Transaction> transaction = transactionRepository.findByOperatorTransactionId(operatorTransactionId);

        if (transaction.isPresent()) {
            String status = getStatusFromOperatorStatus(transaction.get());
            transaction.get().setStatus(TransactionStatus.valueOf(status));
            transactionRepository.save(transaction.get());
        }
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
}
