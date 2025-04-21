package pro.bakoai.apipvittransaction.event.listeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.event.AlertNotificationEvent;
import pro.bakoai.apipvittransaction.services.notifications.NotificationManager;

@Component
@Slf4j
@RequiredArgsConstructor
public class AlertNotificationListener {
    private final NotificationManager notificationManager;

    @EventListener
    public void onAlertNotificationEvent(AlertNotificationEvent event) {
        log.info("Received alert notification: {}", event.getNotification().getTitle());

        notificationManager.sendNotification(event.getNotification());
    }
}
