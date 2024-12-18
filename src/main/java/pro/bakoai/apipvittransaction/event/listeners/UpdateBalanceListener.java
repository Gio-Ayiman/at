package pro.bakoai.apipvittransaction.event.listeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import pro.bakoai.apipvittransaction.event.UpdateBalanceEvent;
import pro.bakoai.apipvittransaction.services.BalanceService;

@Component
@Slf4j
@RequiredArgsConstructor
public class UpdateBalanceListener {
    private final BalanceService balanceService;

//    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @EventListener
    public void onUpdateBalanceEvent(UpdateBalanceEvent event) {
        log.info("Updating balance for operation account: {} and sens {} amount {}", event.getAccountOperation().getCode(), event.getSens(), event.getAmount());
        balanceService.updateBalance(event.getAccountOperation(), event.getAmount(), event.getSens(), event.isMerchantFinalTransaction());
    }
}
