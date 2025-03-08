package pro.bakoai.apipvittransaction.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;
import pro.bakoai.apipvittransaction.entities.dtos.InternalTransactionStatusDto;

@Getter
@Setter
public class UpdateTransactionStatusEvent extends ApplicationEvent {
    private final InternalTransactionStatusDto statusResponse;
    private final String operatorTransactionId;

    public UpdateTransactionStatusEvent(Object source, InternalTransactionStatusDto statusResponse, String operatorTransactionId) {
        super(source);
        this.statusResponse = statusResponse;
        this.operatorTransactionId = operatorTransactionId;
    }
}
