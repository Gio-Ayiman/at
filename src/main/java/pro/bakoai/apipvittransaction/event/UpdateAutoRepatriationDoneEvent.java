package pro.bakoai.apipvittransaction.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;

import java.time.Clock;

@Getter
@Setter
public class UpdateAutoRepatriationDoneEvent extends ApplicationEvent {
    private final String transactionId;
    private final Boolean isRepatriationObject;

    public UpdateAutoRepatriationDoneEvent(Object source, String transactionId, Boolean isRepatriationObject) {
        super(source);
        this.transactionId = transactionId;
        this.isRepatriationObject = isRepatriationObject;
    }
}
