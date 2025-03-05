package pro.bakoai.apipvittransaction.utils;

import java.util.Map;

public class NotificationUtil {

    public static String formatMessage(String message, Map<String, String> params) {
        if (params == null || params.isEmpty()) return message;

        if (message.isEmpty()) return null;

        for (Map.Entry<String, String> entry : params.entrySet()) {
            message = message.replace("{" + entry.getKey() + "}", entry.getValue());
        }

        return message;
    }
}
