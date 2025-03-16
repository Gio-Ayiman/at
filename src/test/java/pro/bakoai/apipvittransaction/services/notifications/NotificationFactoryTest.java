package pro.bakoai.apipvittransaction.services.notifications;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import pro.bakoai.apipvittransaction.enums.NotificationChannel;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class NotificationFactoryTest {

    @MockBean
    private SmsNotificationService smsNotificationService;

    @MockBean
    private EmailNotificationService emailNotificationService;

    @MockBean
    private WhatsAppNotificationService whatsAppNotificationService;

    @Autowired
    private NotificationFactory notificationFactory;

    @Test
    void testGetNotificationService() {
        assertThat(notificationFactory.getNotificationService(NotificationChannel.EMAIL)).isEqualTo(emailNotificationService);
        assertThat(notificationFactory.getNotificationService(NotificationChannel.SMS)).isEqualTo(smsNotificationService);
        assertThat(notificationFactory.getNotificationService(NotificationChannel.WHATSAPP)).isEqualTo(whatsAppNotificationService);
    }
}