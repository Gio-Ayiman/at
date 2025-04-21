package pro.bakoai.apipvittransaction.event.listeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.entities.AbstractTransaction;
import pro.bakoai.apipvittransaction.enums.Sens;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
import pro.bakoai.apipvittransaction.enums.Type;
import pro.bakoai.apipvittransaction.event.SystemAccountAuditInitiatedEvent;
import pro.bakoai.apipvittransaction.event.SendCallbackEvent;
import pro.bakoai.apipvittransaction.event.UpdateAccountCommissionBalanceEvent;
import pro.bakoai.apipvittransaction.event.UpdateTransactionStatusEvent;
import pro.bakoai.apipvittransaction.services.TransactionDispatcherService;

@Slf4j
@Component
@RequiredArgsConstructor
public class UpdateTransactionStatusListener {
    private final TransactionDispatcherService transactionDispatcherService;
    private final ApplicationEventPublisher eventPublisher;

    @EventListener
    public void onUpdateTransactionStatusEvent(UpdateTransactionStatusEvent event) {
        log.info("Received update transaction status event: {}", event.getOperatorTransactionId());

        AbstractTransaction transaction = transactionDispatcherService.findByOperatorTransactionId(event.getOperatorTransactionId());

        boolean callbackHasAlreadySent = transactionDispatcherService.callbackHasAlreadySent(transaction, event.getStatusResponse());
        if (callbackHasAlreadySent) return;

        if (event.getStatusResponse() != null) {
            transactionDispatcherService.updateTransactionStatus(transaction, event.getStatusResponse());

            /*if (event.getStatusResponse().getStatus().equals(TransactionStatus.SUCCESS) && (transaction.getOperation().equals(TransactionOperation.PAYMENT) || transaction.getOperation().equals(TransactionOperation.PHYSICAL_PAYMENT))) {
                try {
                    eventPublisher.publishEvent(new UpdateAccountCommissionBalanceEvent(this, transaction.getFees(), transaction.getOperator(), transaction.getOperation(), transaction.getCurrency(), transaction.getOperatorTransactionId(), Sens.CREDIT, transaction.getTransactionDate(), Type.CREDIT_COMMISSION));
                } catch (Exception e) {
                    log.error("Error update commission account", e);
                }
            }*/

            eventPublisher.publishEvent(new SendCallbackEvent(this, transaction.getOperatorTransactionId()));
        }

    }
}
