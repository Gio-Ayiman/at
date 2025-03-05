package pro.bakoai.apipvittransaction.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.mock.mockito.MockBean;
import pro.bakoai.apipvittransaction.config.NotificationProperties;
import pro.bakoai.apipvittransaction.entities.RepatriationInternalFees;
import pro.bakoai.apipvittransaction.entities.dtos.NotificationDto;
import pro.bakoai.apipvittransaction.enums.NotificationChannel;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class RepatriationInternalFeesServiceTest {

    @Mock
    private NotificationProperties notificationProperties;

    @InjectMocks
    private RepatriationInternalFeesService repatriationInternalFeesService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        when(notificationProperties.getRepatriationPvitMessage())
                .thenReturn("REVERSEMENT COMMISSIONS PVIT {type} pour reference {reference}. DATE {date}, MONTANT {amount} {currency}. Numero {phoneNumber}");

        when(notificationProperties.getRepatriationPvitFeesTitle())
                .thenReturn("REVERSEMENT COMMISSIONS PVIT");

        when(notificationProperties.getRepatriationPvitFeesRecipients())
                .thenReturn(List.of("24174416546", "24177002872"));

    }

    @Test
    void shouldCorrectlyFormatMessage() {
        RepatriationInternalFees repatriationInternalFees = RepatriationInternalFees.builder()
                .reference("REF123")
                .operation(TransactionOperation.PAYMENT)
                .amount(1000.0)
                .currency("CFA")
                .phoneNumber("074416546")
                .transactionDate(LocalDateTime.now())
                .build();

        NotificationDto notification = repatriationInternalFeesService.formatMessage(
                repatriationInternalFees, NotificationChannel.EMAIL, notificationProperties
        );

        String resultMessage = "REVERSEMENT COMMISSIONS PVIT PAIEMENT pour reference REF123. DATE 04-03-2025, MONTANT 1000.0 CFA. Numero 074416546";

        assertThat(notification.getTitle()).isEqualTo("REVERSEMENT COMMISSIONS PVIT");
        assertThat(notification.getRecipients()).contains("24174416546");
        assertThat(notification.getRecipients()).contains("24177002872");
        assertThat(notification.getMessage()).isEqualTo(resultMessage);
    }

}