package pro.bakoai.apipvittransaction.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;
import pro.bakoai.apipvittransaction.services.CronService;

@Getter
@Setter
public class LockMerchantEvent extends ApplicationEvent {
    public LockMerchantEvent(Object object) {
        super(object);
    }
}
