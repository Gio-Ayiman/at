package pro.bakoai.apipvittransaction.services.notifications;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.enums.NotificationChannel;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class NotificationFactory {
    private final Map<String, NotificationService> notificationServices;

    @Autowired
    public NotificationFactory(List<NotificationService> services) {
        this.notificationServices = services.stream()
                .collect(Collectors.toMap(service -> service.getClass().getSimpleName(), service -> service));
    }

    public NotificationService getNotificationService(NotificationChannel channel) {
        return notificationServices.get(channel.getSimpleClassName() + "NotificationService");
    }

}
