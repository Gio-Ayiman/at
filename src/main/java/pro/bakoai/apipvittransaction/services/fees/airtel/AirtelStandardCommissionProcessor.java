package pro.bakoai.apipvittransaction.services.fees.airtel;

import jakarta.persistence.EntityManager;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pro.bakoai.apipvittransaction.entities.TransactionFinal;
import pro.bakoai.apipvittransaction.entities.request.DisbursementAirtelRequest;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.http.entities.DisbursementResponse;
import pro.bakoai.apipvittransaction.repositories.TransactionFinalRepository;
import pro.bakoai.apipvittransaction.services.TransactionServiceV2;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Slf4j
@Service
public class AirtelStandardCommissionProcessor extends AbstractAirtelCommissionProcessor {


    public AirtelStandardCommissionProcessor(TransactionFinalRepository transactionFinalRepository, TransactionServiceV2 transactionService, EntityManager em, ApplicationEventPublisher eventPublisher) {
        super(transactionFinalRepository, transactionService, em, eventPublisher);
    }

    @Override
    public boolean supports(Operator operator) {
        return operator == Operator.AIRTEL_MONEY;
    }

    @Override
    public boolean supportsMethod(String method) {
        return "STANDARD".equalsIgnoreCase(method);
    }

    @Override
    public void processCommission(int limit, String phoneNumber, String type, TransactionOperation operation) {
        log.info("### AirtelStandardCommissionProcessor.processCommission({}, {}) ###", limit, phoneNumber);

        Pageable pageable = PageRequest.of(0, limit);
        LocalDateTime startDate = LocalDateTime.now().minusDays(1).with(LocalTime.MIN);
        LocalDateTime endDate = LocalDateTime.now().minusDays(1).with(LocalTime.MAX);

        List<TransactionFinal> transactions = transactionFinalRepository
                .findAllByOperatorAndCommissionCheckedAndOperationAndTransactionDateBetween(
                        Operator.AIRTEL_MONEY, false, operation, startDate, endDate, pageable);

        if (transactions.isEmpty()) {
            log.info("Aucune transaction à traiter pour la commission Airtel (Standard).");
            return;
        }

        double amount = calculateTotalCommission(transactions);
        String reference = generateCommissionReference();

        DisbursementAirtelRequest request = buildDisbursementRequest(amount, phoneNumber, type, reference);
        DisbursementResponse response = transactionService.proceedDisbursementAirtel(request);

        boolean isSuccess = isTransactionSuccessful(response);


        if (isSuccess) {
            updateCommissionStatus(transactions);
        }

        publishCommissionCreated(reference, LocalDateTime.now(), amount, phoneNumber, "CFA", operation, Operator.AIRTEL_MONEY, isSuccess);
    }
}
