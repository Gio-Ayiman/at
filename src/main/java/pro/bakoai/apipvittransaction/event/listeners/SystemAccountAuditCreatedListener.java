package pro.bakoai.apipvittransaction.event.listeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.event.SystemAccountAuditCreatedEvent;
import pro.bakoai.apipvittransaction.services.SystemAccountAuditService;

@Slf4j
@Component
@RequiredArgsConstructor
public class SystemAccountAuditCreatedListener {
    private final SystemAccountAuditService systemAccountAuditService;

    @EventListener
    public void onSystemAccountAudiCreated(SystemAccountAuditCreatedEvent event) {
        log.info("Repatriation commission created: {}", event);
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
    }


}
