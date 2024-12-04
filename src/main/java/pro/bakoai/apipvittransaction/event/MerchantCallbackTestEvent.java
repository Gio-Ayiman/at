package pro.bakoai.apipvittransaction.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;
import pro.bakoai.apipvittransaction.entities.TransactionTest;

@Getter
@Setter
public class MerchantCallbackTestEvent extends ApplicationEvent {
    private final TransactionTest transactionTest;

    public MerchantCallbackTestEvent(Object source, TransactionTest transactionTest) {
        super(source);
        this.transactionTest = transactionTest;
    }
}
