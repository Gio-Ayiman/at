package pro.bakoai.apipvittransaction.event.listeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.event.UpdateAutoRepatriationDoneEvent;
import pro.bakoai.apipvittransaction.services.TransactionServiceV2;

@Slf4j
@Component
@RequiredArgsConstructor
public class UpdateAutoRepatriationDoneListener {
    private final TransactionServiceV2 transactionService;

    @EventListener
    public void onUpdateAutoRepatriationDone(UpdateAutoRepatriationDoneEvent event) {
        log.info("update auto repatriation done {} {}", event.getTransactionId(), event.getIsRepatriationObject());

        transactionService.updateRepatriationDoneField(event.getTransactionId(), event.getIsRepatriationObject());
    }
}
