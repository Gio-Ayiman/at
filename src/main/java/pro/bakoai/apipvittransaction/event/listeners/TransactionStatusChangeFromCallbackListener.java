package pro.bakoai.apipvittransaction.event.listeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.config.NotificationProperties;
import pro.bakoai.apipvittransaction.entities.dtos.NotificationDto;
import pro.bakoai.apipvittransaction.enums.NotificationChannel;
import pro.bakoai.apipvittransaction.event.TransactionStatusChangeFromCallbackEvent;
import pro.bakoai.apipvittransaction.services.TransactionDispatcherService;
import pro.bakoai.apipvittransaction.services.notifications.NotificationManager;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class TransactionStatusChangeFromCallbackListener {

    private final TransactionDispatcherService transactionDispatcherService;
    private final NotificationManager notificationManager;
    private final NotificationProperties notificationProperties;

    @EventListener
    public void onTransactionStatusChangeFromCallbackEvent(TransactionStatusChangeFromCallbackEvent event) {
        log.info("TransactionStatusChangeFromCallbackEvent received {} {}", event.getTransaction().getOperatorTransactionId(), event.getStatus());

        NotificationDto notificationEmail = transactionDispatcherService.formatMessage(event.getTransaction(), event.getStatus(), notificationProperties, NotificationChannel.EMAIL);
        NotificationDto notificationWhatsApp = transactionDispatcherService.formatMessage(event.getTransaction(), event.getStatus(), notificationProperties, NotificationChannel.WHATSAPP);
        notificationManager.sendNotification(List.of(notificationEmail, notificationWhatsApp));
    }
}
