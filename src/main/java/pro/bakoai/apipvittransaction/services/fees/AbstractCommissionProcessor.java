package pro.bakoai.apipvittransaction.services.fees;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.Transaction;
import pro.bakoai.apipvittransaction.entities.TransactionFinal;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.SequenceName;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.event.CommissionCreatedEvent;
import pro.bakoai.apipvittransaction.http.entities.DisbursementResponse;
import pro.bakoai.apipvittransaction.repositories.TransactionFinalRepository;
import pro.bakoai.apipvittransaction.services.TransactionServiceV2;
import pro.bakoai.apipvittransaction.services.fees.airtel.CommissionCreated;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
public abstract class AbstractCommissionProcessor implements CommissionProcessor {
    protected final TransactionFinalRepository transactionFinalRepository;
    protected final TransactionServiceV2 transactionService;
    protected final EntityManager em;
    protected final ApplicationEventPublisher eventPublisher;


    public double calculateTotalCommission(List<TransactionFinal> transactions) {
        return transactions.stream()
                .mapToDouble(TransactionFinal::getFees)
                .sum();
    }

    public String generateCommissionReference() {
        Long nextVal = Helper.getSequenceNextVal(em, SequenceName.COMMISSION_REF_SEQ.getValue());
        return Helper.generateComRef(nextVal);
    }

    protected void updateCommissionStatus(List<TransactionFinal> transactions) {
        transactions.forEach(transaction -> transaction.setCommissionChecked(true));
        transactionFinalRepository.saveAll(transactions);
    }

    protected void publishCommissionCreated(String reference, LocalDateTime transactionDate, Double amount, String phoneNumber, String currency, TransactionOperation operation, Operator operator, boolean isSuccess) {
        CommissionCreated commissionCreated = CommissionCreated.builder()
                .commissionReference(reference)
                .commissionDate(transactionDate)
                .commissionAmount(amount)
                .commissionCurrency(currency)
                .operation(operation)
                .operator(operator)
                .phoneNumber(phoneNumber)
                .success(isSuccess)
                .build();

        eventPublisher.publishEvent(new CommissionCreatedEvent(this, commissionCreated));
    }
}
