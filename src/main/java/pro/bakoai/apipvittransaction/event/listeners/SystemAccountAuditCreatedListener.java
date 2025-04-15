package pro.bakoai.apipvittransaction.event.listeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.enums.Sens;
import pro.bakoai.apipvittransaction.enums.Type;
import pro.bakoai.apipvittransaction.event.SystemAccountAuditCreatedEvent;
import pro.bakoai.apipvittransaction.event.UpdateAccountCommissionBalanceEvent;
import pro.bakoai.apipvittransaction.services.SystemAccountAuditService;

import java.time.LocalDateTime;

@Slf4j
@Component
@RequiredArgsConstructor
public class SystemAccountAuditCreatedListener {
    private final SystemAccountAuditService systemAccountAuditService;
    private final ApplicationEventPublisher eventPublisher;

    @EventListener
    public void onSystemAccountAudiCreated(SystemAccountAuditCreatedEvent event) {
        log.info("Repatriation commission created: {}", event.getCommissionCreated().getCommissionReference());
        systemAccountAuditService.save(
                event.getCommissionCreated(),
                event.getMode(),
                event.getStatus(),
                event.getSystemAccount(),
                event.getType(),
                event.getOperator(),
                event.getOperation(),
                event.getTransactionDate()
        );

        eventPublisher.publishEvent(new UpdateAccountCommissionBalanceEvent(this, event.getCommissionCreated().getCommissionAmount(), event.getOperator(), event.getOperation(), null, null, Sens.DEBIT, LocalDateTime.now(), Type.DEBIT_COMMISSION));

    }


}
