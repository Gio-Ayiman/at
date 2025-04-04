package pro.bakoai.apipvittransaction.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;
import pro.bakoai.apipvittransaction.entities.dtos.NotificationDto;
import pro.bakoai.apipvittransaction.services.fees.AbstractCommissionProcessor;

@Getter
@Setter
public class AlertNotificationEvent extends ApplicationEvent {
    private NotificationDto notification;

    public AlertNotificationEvent(Object object, NotificationDto notification) {
        super(object);
        this.notification = notification;
    }
}
