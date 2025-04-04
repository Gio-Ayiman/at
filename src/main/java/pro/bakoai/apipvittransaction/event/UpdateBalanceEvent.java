package pro.bakoai.apipvittransaction.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;
import pro.bakoai.apipvittransaction.entities.AccountOperation;
import pro.bakoai.apipvittransaction.enums.Sens;

@Getter
@Setter
public class    UpdateBalanceEvent extends ApplicationEvent {
    private AccountOperation accountOperation;
    private Double amount;
    private Sens sens;
    private boolean isMerchantFinalTransaction;

    public UpdateBalanceEvent(Object source, AccountOperation accountOperation, Double amount, Sens sens, boolean isMerchantFinalTransaction) {
        super(source);
        this.accountOperation = accountOperation;
        this.amount = amount;
        this.sens = sens;
        this.isMerchantFinalTransaction = isMerchantFinalTransaction;
    }
}
