package pro.bakoai.apipvittransaction.services.notifications;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.entities.dtos.NotificationDto;
import pro.bakoai.apipvittransaction.http.services.ApiBomService;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailNotificationService implements NotificationService {

    private final ApiBomService apiBomService;


    @Override
    public void sendNotification(NotificationDto notification) {
        log.info("Sending email notification {}", notification.getTitle());

        apiBomService.notify(notification);
    }
}
