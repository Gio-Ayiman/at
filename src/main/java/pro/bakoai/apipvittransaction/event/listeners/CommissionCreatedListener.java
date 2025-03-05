package pro.bakoai.apipvittransaction.event.listeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;
import pro.bakoai.apipvittransaction.event.CommissionCreatedEvent;
import pro.bakoai.apipvittransaction.services.RepatriationInternalFeesService;

@Slf4j
@Component
@RequiredArgsConstructor
public class CommissionCreatedListener {

    private final RepatriationInternalFeesService repatriationInternalFeesService;

    @TransactionalEventListener
    public void onCommissionCreated(CommissionCreatedEvent event) {
        log.info("CommissionCreatedEvent received with reference {}", event.getCommission().getCommissionReference());
        repatriationInternalFeesService.save(event.getCommission());
    }
}
