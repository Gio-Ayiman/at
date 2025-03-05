package pro.bakoai.apipvittransaction.services.notifications;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.entities.dtos.NotificationDto;
import pro.bakoai.apipvittransaction.enums.NotificationChannel;

@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationManager {
    private final NotificationFactory notificationFactory;


    public void sendNotification(NotificationDto notification) {
        NotificationChannel channel = NotificationChannel.fromValue(notification.getChannel());
        NotificationService service = notificationFactory.getNotificationService(channel);

        if (service == null) throw new UnprocessableOperationException(ErrorEnum.INTERNAL_SERVER_ERROR);

        service.sendNotification(notification);

    }
}
