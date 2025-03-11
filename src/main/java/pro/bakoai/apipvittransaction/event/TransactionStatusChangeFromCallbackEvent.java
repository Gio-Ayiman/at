package pro.bakoai.apipvittransaction.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;
import pro.bakoai.apipvittransaction.entities.AbstractTransaction;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
import pro.bakoai.apipvittransaction.services.TransactionDispatcherService;

@Getter
@Setter
public class TransactionStatusChangeFromCallbackEvent extends ApplicationEvent {
    private final AbstractTransaction transaction;
    private final TransactionStatus status;


    public TransactionStatusChangeFromCallbackEvent(Object source, AbstractTransaction transaction, TransactionStatus status) {
        super(source);
        this.transaction = transaction;
        this.status = status;
    }
}
