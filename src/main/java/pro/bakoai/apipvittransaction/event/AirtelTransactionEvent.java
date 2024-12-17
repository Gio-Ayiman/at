package pro.bakoai.apipvittransaction.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;
import org.springframework.context.ApplicationEventPublisher;
import pro.bakoai.apipvittransaction.entities.request.CollectionAirtelRequest;
import pro.bakoai.apipvittransaction.entities.request.DisbursementAirtelRequest;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;

@Getter
@Setter
public class AirtelTransactionEvent extends ApplicationEvent {
    private final CollectionAirtelRequest collectionAirtelRequest;
    private final DisbursementAirtelRequest disbursementAirtelRequest;
    private final TransactionOperation operation;
    private final String country;
    private final String currency;

    public AirtelTransactionEvent(Object source, CollectionAirtelRequest collectionAirtelRequest, DisbursementAirtelRequest disbursementAirtelRequest, TransactionOperation operation, String country, String currency) {
        super(source);
        this.collectionAirtelRequest = collectionAirtelRequest;
        this.disbursementAirtelRequest = disbursementAirtelRequest;
        this.operation = operation;
        this.country = country;
        this.currency = currency;
    }
}
