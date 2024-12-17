package pro.bakoai.apipvittransaction.event.listeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.event.MoovTransactionEvent;

@Slf4j
@Component
@RequiredArgsConstructor
public class MoovTransactionEventListener {

    @EventListener
    public void onMoovTransactionEvent(MoovTransactionEvent event) {}
}
