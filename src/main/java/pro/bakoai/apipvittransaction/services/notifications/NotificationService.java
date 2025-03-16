package pro.bakoai.apipvittransaction.services.notifications;

import pro.bakoai.apipvittransaction.entities.dtos.NotificationDto;

public interface NotificationService {
    void sendNotification(NotificationDto notification);
}
