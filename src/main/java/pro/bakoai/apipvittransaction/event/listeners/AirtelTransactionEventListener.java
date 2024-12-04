package pro.bakoai.apipvittransaction.event.listeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.event.AirtelTransactionEvent;
import pro.bakoai.apipvittransaction.http.services.AirtelService;

@Slf4j
@Component
@RequiredArgsConstructor
public class AirtelTransactionEventListener {
    private final AirtelService airtelService;


    @EventListener
    public Object onAirtelTransactionEvent(AirtelTransactionEvent event) {
        switch (event.getOperation()) {
            case PAYMENT -> {
                return airtelService.collection(event.getCollectionAirtelRequest(), event.getCountry(), event.getCurrency());
            }
            case GIVE_CHANGE -> {
                return airtelService.disbursement(event.getDisbursementAirtelRequest(), event.getCountry(), event.getCurrency());
            }

            default -> throw new UnprocessableOperationException(ErrorEnum.OPERATOR_FEATURE_NOT_IMPLEMENTED);
        }
    }
}
