package pro.bakoai.apipvittransaction.event.listeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.entities.AbstractTransaction;
import pro.bakoai.apipvittransaction.entities.Transaction;
import pro.bakoai.apipvittransaction.entities.TransactionFinal;
import pro.bakoai.apipvittransaction.enums.Sens;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
import pro.bakoai.apipvittransaction.event.MerchantCallbackEvent;
import pro.bakoai.apipvittransaction.event.RepatriationInitiatedEvent;
import pro.bakoai.apipvittransaction.event.TransactionStatusUpdatedEvent;
import pro.bakoai.apipvittransaction.event.UpdateBalanceEvent;
import pro.bakoai.apipvittransaction.mappers.TransactionMapper;
import pro.bakoai.apipvittransaction.repositories.TransactionFinalRepository;
import pro.bakoai.apipvittransaction.repositories.TransactionRepository;

@Slf4j
@Component
@RequiredArgsConstructor
public class TransactionStatusUpdatedListener {
    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;
    private final TransactionFinalRepository transactionFinalRepository;
    private final ApplicationEventPublisher eventPublisher;

    @EventListener
    public void onTransactionStatusUpdated(TransactionStatusUpdatedEvent event) {
        log.info("Processing TransactionStatusUpdatedEvent for transaction: {}", event.getTransactionId());

        Transaction transaction = transactionRepository.findByOperatorTransactionId(event.getTransactionId())
                .orElseThrow(() -> new UnprocessableOperationException(ErrorEnum.TRANSACTION_NOT_FOUND));
        Transaction updated = (Transaction) transactionMapper.updateTransactionStatus(transaction, event.getStatus(), "CALLBACK");
        TransactionFinal transactionFinal = null;

        if (event.getStatus().equals(TransactionStatus.SUCCESS)) {
            transactionFinal = transactionMapper.toTransactionFinal(updated);
            transactionFinalRepository.save(transactionFinal);
            transactionRepository.deleteById(updated.getId());

            try {
                eventPublisher.publishEvent(new UpdateBalanceEvent(this, transactionFinal.getAccountOperation(), transactionFinal.getAmountReversed(), Sens.CREDIT));
            } catch (Exception e) {
                log.error("Error on updating balance", e);
            }


        } else {
            transactionRepository.save(updated);
        }

        AbstractTransaction transactionToSendCallback = transactionFinal != null ? transactionFinal : updated;


        try {
            if (event.getStatus().equals(TransactionStatus.SUCCESS) && transactionToSendCallback.getOperation().equals(TransactionOperation.PAYMENT)) {
                eventPublisher.publishEvent(new RepatriationInitiatedEvent(
                        this,
                        transactionToSendCallback.getAccountOperation().getCode(),
                        transactionToSendCallback.getAmountReversed(),
                        transactionToSendCallback.getOperatorTransactionId()
                ));
            }

        } catch (Exception e) {
            log.error("Error on repatriation ", e);
        }

        try {
            eventPublisher.publishEvent(new MerchantCallbackEvent(this, transactionToSendCallback.getOperatorTransactionId()));
        } catch (Exception e) {
            log.error("Error on sending callback to merchant", e);
        }

    }
}
