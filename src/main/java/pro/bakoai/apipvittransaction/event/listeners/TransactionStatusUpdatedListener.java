package pro.bakoai.apipvittransaction.event.listeners;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.AbstractTransaction;
import pro.bakoai.apipvittransaction.entities.Transaction;
import pro.bakoai.apipvittransaction.entities.TransactionFinal;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
import pro.bakoai.apipvittransaction.event.MerchantCallbackEvent;
import pro.bakoai.apipvittransaction.event.RepatriationInitiatedEvent;
import pro.bakoai.apipvittransaction.event.TransactionStatusUpdatedEvent;
import pro.bakoai.apipvittransaction.http.config.ApplicationProperties;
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
    private final ApplicationProperties applicationProperties;

    @PersistenceContext
    private EntityManager entityManager;

    @EventListener
    public void onTransactionStatusUpdated(TransactionStatusUpdatedEvent event) {
        log.info("Processing TransactionStatusUpdatedEvent for transaction: {}", event.getTransactionId());

        Transaction transaction = transactionRepository.findByOperatorTransactionId(event.getTransactionId())
                .orElseThrow(() -> new UnprocessableOperationException(ErrorEnum.TRANSACTION_NOT_FOUND));
        Transaction updated = (Transaction) transactionMapper.updateTransactionStatus(transaction, event.getStatus(), "CALLBACK");

        if (proceedIfCallbackHasAlreadySent(updated, event.getStatus())) return;

        /*if (Helper.isRepatriationAccountIsMerchant(entityManager, updated.getAccountOperation())) {
            updated.setChecked(true);
        }*/

        updated.setSms(event.getSms());
        updated.setRealOperatorTransactionId(event.getRealOperatorTransactionId());

        if (event.getStatus().equals(TransactionStatus.SUCCESS)) {
            updated.setResponseCode(applicationProperties.getTransactionSuccessCode());
        } else {
            updated.setResponseCode(applicationProperties.getTransactionFailedCode());
        }

        log.info("Saving TransactionStatusUpdatedEvent for transaction: {}", event.getTransactionId());
        log.info("Status {}", updated.getStatus());
        transactionRepository.save(updated);


        try {
            if (event.getStatus().equals(TransactionStatus.SUCCESS) && transaction.getOperation().equals(TransactionOperation.PAYMENT)) {
                eventPublisher.publishEvent(new RepatriationInitiatedEvent(
                        this,
                        transaction.getAccountOperation().getCode(),
                        transaction.getAmountReversed(),
                        transaction.getOperatorTransactionId(),
                        transaction.getAccountOperation().getBalance() - transaction.getAmountReversed()
                ));
            }

        } catch (Exception e) {
            log.error("Error on repatriation ", e);
        }

        try {
            eventPublisher.publishEvent(new MerchantCallbackEvent(this, transaction.getOperatorTransactionId()));
        } catch (Exception e) {
            log.error("Error on sending callback to merchant", e);
        }

    }

    public boolean proceedIfCallbackHasAlreadySent(AbstractTransaction transaction, TransactionStatus status) {
        log.info("#### TransactionService.proceedIfCallbackHasAlreadySent");
        if (transaction.getStatus().equals(TransactionStatus.FAILED) && status.equals(TransactionStatus.SUCCESS)) {
            transaction.setStatus(status);
            AbstractTransaction transToSendCallback = null;

            if (transaction instanceof TransactionFinal trans)
                transToSendCallback = transactionFinalRepository.save(trans);

            if (transaction instanceof Transaction trans)
                transToSendCallback = transactionRepository.save(trans);

            if (transToSendCallback != null) {
                try {
                    eventPublisher.publishEvent(new MerchantCallbackEvent(this, transaction.getOperatorTransactionId()));
                } catch (Exception e) {
                    log.error("Error on sending callback to merchant", e);
                }

                if (transaction instanceof Transaction trans)
                    transactionRepository.save(trans);
            }

            log.info("### Callback has already sent ####");

            return true;
        }

        if (transaction.getStatus().equals(TransactionStatus.SUCCESS) && status.equals(TransactionStatus.FAILED)) {
            // TODO : Implement send alert by email or WhatsApp
            log.info("### Callback has already sent ####");
            return true;
        }

        return false;
    }
}
