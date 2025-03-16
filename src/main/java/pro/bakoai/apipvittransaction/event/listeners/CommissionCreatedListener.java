package pro.bakoai.apipvittransaction.event.listeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.config.NotificationProperties;
import pro.bakoai.apipvittransaction.entities.RepatriationInternalFees;
import pro.bakoai.apipvittransaction.entities.dtos.NotificationDto;
import pro.bakoai.apipvittransaction.enums.NotificationChannel;
import pro.bakoai.apipvittransaction.event.CommissionCreatedEvent;
import pro.bakoai.apipvittransaction.services.RepatriationInternalFeesService;
import pro.bakoai.apipvittransaction.services.notifications.NotificationManager;

@Slf4j
@Component
@RequiredArgsConstructor
public class CommissionCreatedListener {

    private final RepatriationInternalFeesService repatriationInternalFeesService;
    private final NotificationProperties notificationProperties;
    private final NotificationManager notificationManager;

    @Async
    @EventListener
    public void onCommissionCreated(CommissionCreatedEvent event) {
        log.info("CommissionCreatedEvent received with reference {}", event.getCommission().getCommissionReference());
        RepatriationInternalFees repatriationInternalFees = repatriationInternalFeesService.save(event.getCommission());
        NotificationDto notification = repatriationInternalFeesService.formatMessage(repatriationInternalFees, NotificationChannel.WHATSAPP, notificationProperties);
        notificationManager.sendNotification(notification);
    }

}
