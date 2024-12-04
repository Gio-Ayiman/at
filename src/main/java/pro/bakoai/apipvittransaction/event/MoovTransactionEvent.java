package pro.bakoai.apipvittransaction.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;
import pro.bakoai.apipvittransaction.http.entities.request.TransactionMoovRequest;

@Getter
@Setter
public class MoovTransactionEvent extends ApplicationEvent {
    private final TransactionMoovRequest transactionMoovRequest;

    public MoovTransactionEvent(Object source, TransactionMoovRequest transactionMoovRequest) {
        super(source);
        this.transactionMoovRequest = transactionMoovRequest;
    }
}
