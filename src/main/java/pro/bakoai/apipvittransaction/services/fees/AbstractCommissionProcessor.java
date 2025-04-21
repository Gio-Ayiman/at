package pro.bakoai.apipvittransaction.services.fees;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import pro.bakoai.apipvittransaction.config.NotificationProperties;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.SystemAccount;
import pro.bakoai.apipvittransaction.entities.SystemAccountAudit;
import pro.bakoai.apipvittransaction.entities.Transaction;
import pro.bakoai.apipvittransaction.entities.TransactionFinal;
import pro.bakoai.apipvittransaction.entities.dtos.NotificationDto;
import pro.bakoai.apipvittransaction.enums.*;
import pro.bakoai.apipvittransaction.event.AlertNotificationEvent;
import pro.bakoai.apipvittransaction.event.CommissionCreatedEvent;
import pro.bakoai.apipvittransaction.event.UpdateAccountCommissionBalanceEvent;
import pro.bakoai.apipvittransaction.http.entities.DisbursementResponse;
import pro.bakoai.apipvittransaction.repositories.SystemAccountAuditRepository;
import pro.bakoai.apipvittransaction.repositories.TransactionFinalRepository;
import pro.bakoai.apipvittransaction.services.SystemAccountAuditService;
import pro.bakoai.apipvittransaction.services.TransactionServiceV2;
import pro.bakoai.apipvittransaction.services.fees.airtel.CommissionCreated;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
public abstract class AbstractCommissionProcessor implements CommissionProcessor {
    protected final SystemAccountAuditService systemAccountAuditService;
    protected final TransactionServiceV2 transactionService;
    protected final ApplicationEventPublisher eventPublisher;
    protected final NotificationProperties notificationProperties;


    protected void updateCommissionStatus(SystemAccountAudit systemAccountAudit, double amount, RepatriationStatus status, boolean isSuccess, Operator operator, TransactionOperation operation) {
        systemAccountAudit.setStatus(status);
        systemAccountAudit.setSuccess(isSuccess);
        systemAccountAuditService.update(systemAccountAudit);

        NotificationDto notification = systemAccountAuditService.formatMessage(systemAccountAudit, NotificationChannel.WHATSAPP, notificationProperties);

        try {
            eventPublisher.publishEvent(new AlertNotificationEvent(this, notification));
        } catch (Exception e) {
            log.info("Error while publishing alert notification for commission {}", amount);
            log.error(e.getMessage(), e);
        }

        if (RepatriationStatus.FAILED.equals(status)) {
            eventPublisher.publishEvent(new UpdateAccountCommissionBalanceEvent(this, amount, operator, operation, systemAccountAudit.getCurrency(), null, Sens.CREDIT, LocalDateTime.now(), Type.REFUND_COMMISSION));
        }
    }
}
