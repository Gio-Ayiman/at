package pro.bakoai.apipvittransaction.mappers;

import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.entities.SystemAccount;
import pro.bakoai.apipvittransaction.entities.SystemAccountAudit;
import pro.bakoai.apipvittransaction.enums.*;
import pro.bakoai.apipvittransaction.services.fees.airtel.CommissionCreated;

import java.time.LocalDateTime;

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

    public SystemAccountAudit toSystemAccountAudit(CommissionCreated commissionCreated, RepatriationMode mode, RepatriationStatus status, SystemAccount systemAccount, Type type, Operator operator, TransactionOperation operation, LocalDateTime transactionDate, Double balanceBefore, Double balanceAfter) {
        SystemAccountAudit systemAccountAudit = toSystemAccountAudit(commissionCreated);

        systemAccountAudit.setMode(mode);
        systemAccountAudit.setStatus(status);
        systemAccountAudit.setSystemAccount(systemAccount);
        systemAccountAudit.setType(type);
        systemAccountAudit.setOperator(operator);
        systemAccountAudit.setOperation(operation);
        systemAccountAudit.setTransactionDate(transactionDate);
        systemAccountAudit.setBalanceBefore(balanceBefore);
        systemAccountAudit.setBalanceAfter(balanceAfter);

        return systemAccountAudit;
    }
}
