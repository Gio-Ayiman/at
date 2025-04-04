package pro.bakoai.apipvittransaction.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.Sens;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;

@Getter
@Setter
public class UpdateAccountCommissionBalanceEvent extends ApplicationEvent {
    private Double commission;
    private Operator operator;
    private TransactionOperation operation;
    private String currency;
    private String transactionId;
    private Sens sens;

    public UpdateAccountCommissionBalanceEvent(Object source, Double commission, Operator operator, TransactionOperation operation, String currency, String transactionId, Sens sens) {
        super(source);
        this.commission = commission;
        this.operator = operator;
        this.operation = operation;
        this.currency = currency;
        this.transactionId = transactionId;
        this.sens = sens;
    }
}
