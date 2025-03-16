package pro.bakoai.apipvittransaction.event.listeners;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.ApplicationEventPublisher;
import pro.bakoai.apipvittransaction.event.CommissionCreatedEvent;
import pro.bakoai.apipvittransaction.services.RepatriationInternalFeesService;
import pro.bakoai.apipvittransaction.services.fees.airtel.CommissionCreated;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@SpringBootTest
class CommissionCreatedListenerTest {

    @Autowired
    private ApplicationEventPublisher publisher;

    @MockBean
    private RepatriationInternalFeesService repatriationInternalFeesService;

    @Test
    void shouldCorrectlyListeningCommissionCreatedEvent() {
        CommissionCreatedEvent event = new CommissionCreatedEvent(this, CommissionCreated.builder()
                .commissionReference("REF11")
                .build());

        publisher.publishEvent(event);

        verify(repatriationInternalFeesService, times(1)).save(event.getCommission());
    }
}