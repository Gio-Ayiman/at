package pro.bakoai.apipvittransaction.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;
@Getter
@Setter
public class RepatriationInitiatedEvent extends ApplicationEvent {
    private final String accountOperationCode;
    private final Double transactionAmount;
    private final String transactionReference;

    public RepatriationInitiatedEvent(Object source, String accountOperationCode, Double transactionAmount, String transactionReference) {
        super(source);
        this.accountOperationCode = accountOperationCode;
        this.transactionAmount = transactionAmount;
        this.transactionReference = transactionReference;
    }
}
