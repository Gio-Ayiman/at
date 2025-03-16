package pro.bakoai.apipvittransaction.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;
import pro.bakoai.apipvittransaction.services.fees.airtel.CommissionCreated;

@Getter
@Setter
public class CommissionCreatedEvent extends ApplicationEvent {
    private CommissionCreated commission;

    public CommissionCreatedEvent(Object source, CommissionCreated commission) {
        super(source);
        this.commission = commission;
    }
}
