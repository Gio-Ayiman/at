package pro.bakoai.apipvittransaction.services.fees.airtel;

import jakarta.persistence.EntityManager;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import pro.bakoai.apipvittransaction.entities.request.DisbursementAirtelRequest;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
import pro.bakoai.apipvittransaction.http.entities.DisbursementResponse;
import pro.bakoai.apipvittransaction.repositories.TransactionFinalRepository;
import pro.bakoai.apipvittransaction.services.TransactionServiceV2;
import pro.bakoai.apipvittransaction.services.fees.AbstractCommissionProcessor;

@Slf4j
public abstract class AbstractAirtelCommissionProcessor extends AbstractCommissionProcessor {
    public AbstractAirtelCommissionProcessor(TransactionFinalRepository transactionFinalRepository, TransactionServiceV2 transactionService, EntityManager em, ApplicationEventPublisher eventPublisher) {
        super(transactionFinalRepository, transactionService, em, eventPublisher);
    }


    protected boolean isTransactionSuccessful(DisbursementResponse response) {
        return response != null && response.getStatus() != null
                && response.getStatus().getStatus().equals(TransactionStatus.SUCCESS);
    }

    protected DisbursementAirtelRequest buildDisbursementRequest(double amount, String phoneNumber, String type, String reference) {
        return DisbursementAirtelRequest.builder()
                .xCountry("GA")
                .currency("CFA")
                .amount(amount)
                .type(type)
                .msisdn(phoneNumber)
                .transactionId(reference)
                .reference(reference)
                .build();
    }
}
