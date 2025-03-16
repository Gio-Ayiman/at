package pro.bakoai.apipvittransaction.event.listeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.event.CallbackResponseEvent;
import pro.bakoai.apipvittransaction.services.TransactionDispatcherService;

@Slf4j
@Component
@RequiredArgsConstructor
public class CallbackResponseListener {
    private final TransactionDispatcherService transactionDispatcherService;

    @EventListener
    public void onCallbackResponse(CallbackResponseEvent event) {
        log.info("Callback Response Event received {}", event.getCallbackResponse().getTransactionId());

        transactionDispatcherService.updateTransactionOnCallbackResponse(event.getCallbackResponse());
    }
}
