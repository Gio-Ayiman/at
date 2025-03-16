package pro.bakoai.apipvittransaction.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;

@Getter
@AllArgsConstructor
public enum NotificationChannel {
    EMAIL("email", "Email"),
    SMS("sms", "Sms"),
    WHATSAPP("whatsapp", "WhatsApp");

    private final String value;
    private final String simpleClassName;

    public static NotificationChannel fromValue(String value) {
        for (NotificationChannel channel : NotificationChannel.values()) {
            if (channel.getValue().equals(value)) {
                return channel;
            }
        }

        throw new UnprocessableOperationException(ErrorEnum.INTERNAL_SERVER_ERROR);
    }
}
