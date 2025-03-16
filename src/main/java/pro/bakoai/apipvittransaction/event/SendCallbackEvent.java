package pro.bakoai.apipvittransaction.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;
@Getter
@Setter
public class SendCallbackEvent extends ApplicationEvent {
    private final String transactionId;

    public SendCallbackEvent(Object source, String transactionId) {
        super(source);
        this.transactionId = transactionId;
    }
}
