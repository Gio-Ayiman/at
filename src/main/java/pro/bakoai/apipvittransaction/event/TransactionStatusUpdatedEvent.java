package pro.bakoai.apipvittransaction.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;

@Getter
@Setter
public class TransactionStatusUpdatedEvent extends ApplicationEvent {
    private final String transactionId;
    private final TransactionStatus status;
    private final String sms;

    public TransactionStatusUpdatedEvent(Object source, String transactionId, TransactionStatus status, String sms) {
        super(source);
        this.transactionId = transactionId;
        this.status = status;
        this.sms = sms;
    }
}

