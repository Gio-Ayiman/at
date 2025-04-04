package pro.bakoai.apipvittransaction.mappers;

import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.entities.SystemAccount;
import pro.bakoai.apipvittransaction.entities.SystemAccountAudit;
import pro.bakoai.apipvittransaction.enums.RepatriationMode;
import pro.bakoai.apipvittransaction.enums.RepatriationStatus;
import pro.bakoai.apipvittransaction.enums.Type;
import pro.bakoai.apipvittransaction.services.fees.airtel.CommissionCreated;

@Service
public class SystemAccountAuditMapper {


    public SystemAccountAudit toSystemAccountAudit(CommissionCreated commission) {
        if (commission == null) {
            return null;
        }


        return SystemAccountAudit.builder()
                .reference(commission.getCommissionReference())
                .initiatedAt(commission.getCommissionDate())
                .amount(commission.getCommissionAmount())
                .currency(commission.getCommissionCurrency())
                .operation(commission.getOperation())
                .operator(commission.getOperator())
                .phoneNumber(commission.getPhoneNumber())
                .success(commission.isSuccess())
                .build();

    }

    public SystemAccountAudit toSystemAccountAudit(CommissionCreated commissionCreated, RepatriationMode mode, RepatriationStatus status, SystemAccount systemAccount, Type type) {
        SystemAccountAudit systemAccountAudit = toSystemAccountAudit(commissionCreated);

        systemAccountAudit.setMode(mode);
        systemAccountAudit.setStatus(status);
        systemAccountAudit.setSystemAccount(systemAccount);
        systemAccountAudit.setType(type);

        return systemAccountAudit;
    }
}
