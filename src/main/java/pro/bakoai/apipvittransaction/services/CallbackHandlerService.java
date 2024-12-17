package pro.bakoai.apipvittransaction.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
import pro.bakoai.apipvittransaction.event.TransactionStatusUpdatedEvent;

@Service
@Slf4j
@RequiredArgsConstructor
public class CallbackHandlerService {
    private final ApplicationEventPublisher eventPublisher;

    @Transactional
    public void handleOperatorCallback(String transactionId, TransactionStatus status, String sms) {
        log.info("Handling callback from operator for transaction: {} with status: {}", transactionId, status);
        eventPublisher.publishEvent(new TransactionStatusUpdatedEvent(this, transactionId, status, sms));
    }
}
