package pro.bakoai.apipvittransaction.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;
import pro.bakoai.apipvittransaction.entities.CallbackResponse;

@Getter
@Setter
public class CallbackResponseEvent extends ApplicationEvent {
    private final CallbackResponse callbackResponse;

    public CallbackResponseEvent(Object source, CallbackResponse callbackResponse) {
        super(source);
        this.callbackResponse = callbackResponse;
    }
}
