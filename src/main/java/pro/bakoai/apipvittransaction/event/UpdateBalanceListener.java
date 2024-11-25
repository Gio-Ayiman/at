package pro.bakoai.apipvittransaction.event;

import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.services.AccountOperationService;

@Component
public class UpdateBalanceListener {
    private final AccountOperationService accountOperationService;

    public UpdateBalanceListener(AccountOperationService accountOperationService) {
        this.accountOperationService = accountOperationService;
    }

    @EventListener
    public void onUpdateBalanceEvent(UpdateBalanceEvent updateBalanceEvent) {
        accountOperationService.updateBalance(updateBalanceEvent.getAccountOperation().getCode(), updateBalanceEvent.getAmount(), updateBalanceEvent.getSens());
    }
}
