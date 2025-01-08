package pro.bakoai.apipvittransaction.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;
@Getter
@Setter
public class ResendCallbackEvent extends ApplicationEvent {
    private final String transactionId;

    public ResendCallbackEvent(Object source, String transactionId) {
        super(source);
        this.transactionId = transactionId;
    }
}
