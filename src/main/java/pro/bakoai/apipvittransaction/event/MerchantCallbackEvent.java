package pro.bakoai.apipvittransaction.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;
import pro.bakoai.apipvittransaction.entities.AbstractTransaction;
@Getter
@Setter
public class MerchantCallbackEvent extends ApplicationEvent {
    private final String transactionId;

    public MerchantCallbackEvent(Object source, String transactionId) {
        super(source);
        this.transactionId = transactionId;
    }

}
