package pro.bakoai.apipvittransaction.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum NotificationChannel {
    EMAIL("email", "Email"),
    SMS("sms", "Sms"),
    WHATSAPP("whatsapp", "WhatsApp");

    private final String value;
    private final String simpleClassName;
}
