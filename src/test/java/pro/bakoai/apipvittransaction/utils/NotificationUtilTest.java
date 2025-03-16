package pro.bakoai.apipvittransaction.utils;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class NotificationUtilTest {


    @Test
    void shouldCorrectlyFormatMessage() {
        String message = "REVERSEMENT COMMISSIONS PVIT {type}. DATE {date}, MONTANT {amount} {currency}. Numero {phoneNumber}";

        Map<String, String> params = Map.of(
                "type", "RENDU_MONNAIE",
                "date", "19/03/2025",
                "amount", "2000.00",
                "currency", "XAF",
                "phoneNumber", "24174416546"
        );

        String resultMessage = "REVERSEMENT COMMISSIONS PVIT RENDU_MONNAIE. DATE 19/03/2025, MONTANT 2000.00 XAF. Numero 24174416546";

        String result = NotificationUtil.formatMessage(message, params);

        assertEquals(resultMessage, result);

    }

}