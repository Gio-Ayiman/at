package pro.bakoai.apipvittransaction.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;
import pro.bakoai.apipvittransaction.entities.SystemAccount;
import pro.bakoai.apipvittransaction.enums.*;
import pro.bakoai.apipvittransaction.services.fees.airtel.CommissionCreated;

import java.time.LocalDateTime;

@Getter
@Setter
public class SystemAccountAuditCreatedEvent extends ApplicationEvent {
    private CommissionCreated commissionCreated;
    private RepatriationMode mode;
    private RepatriationStatus status;
    private SystemAccount systemAccount;
    private Type type;
    private Operator operator;
    private TransactionOperation operation;
    private LocalDateTime transactionDate;
    private Double balanceBefore;
    private Double balanceAfter;

    public SystemAccountAuditCreatedEvent(Object source, CommissionCreated commissionCreated, RepatriationMode mode, RepatriationStatus status, SystemAccount systemAccount, Type type, Operator operator, TransactionOperation operation, LocalDateTime transactionDate, Double balanceBefore, Double balanceAfter) {
        super(source);
        this.commissionCreated = commissionCreated;
        this.mode = mode;
        this.status = status;
        this.systemAccount = systemAccount;
        this.type = type;
        this.operator = operator;
        this.operation = operation;
        this.transactionDate = transactionDate;
        this.balanceBefore = balanceBefore;
        this.balanceAfter = balanceAfter;
    }
}
