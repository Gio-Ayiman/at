package pro.bakoai.apipvittransaction.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;
import pro.bakoai.apipvittransaction.entities.SystemAccount;
import pro.bakoai.apipvittransaction.enums.RepatriationMode;
import pro.bakoai.apipvittransaction.enums.RepatriationStatus;
import pro.bakoai.apipvittransaction.enums.Type;
import pro.bakoai.apipvittransaction.services.fees.airtel.CommissionCreated;

@Getter
@Setter
public class SystemAccountAuditCreatedEvent extends ApplicationEvent {
    private CommissionCreated commissionCreated;
    private RepatriationMode mode;
    private RepatriationStatus status;
    private SystemAccount systemAccount;
    private Type type;

    public SystemAccountAuditCreatedEvent(Object source, CommissionCreated commissionCreated, RepatriationMode mode, RepatriationStatus status, SystemAccount systemAccount, Type type) {
        super(source);
        this.commissionCreated = commissionCreated;
        this.mode = mode;
        this.status = status;
        this.systemAccount = systemAccount;
        this.type = type;
    }
}
