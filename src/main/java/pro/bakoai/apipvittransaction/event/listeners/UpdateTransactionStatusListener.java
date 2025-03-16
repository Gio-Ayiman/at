package pro.bakoai.apipvittransaction.event.listeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.entities.AbstractTransaction;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
import pro.bakoai.apipvittransaction.event.RepatriationInitiatedEvent;
import pro.bakoai.apipvittransaction.event.SendCallbackEvent;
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

            if (event.getStatusResponse().getStatus().equals(TransactionStatus.SUCCESS) && transaction.getOperation().equals(TransactionOperation.PAYMENT)) {
                eventPublisher.publishEvent(new RepatriationInitiatedEvent(
                        this,
                        transaction.getAccountOperation().getCode(),
                        transaction.getAmountReversed(),
                        transaction.getOperatorTransactionId(),
                        transaction.getAccountOperation().getBalance() - transaction.getAmountReversed()
                ));
            }

            eventPublisher.publishEvent(new SendCallbackEvent(this, transaction.getOperatorTransactionId()));
        }

    }
}
