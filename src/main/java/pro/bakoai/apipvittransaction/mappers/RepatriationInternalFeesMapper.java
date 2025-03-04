package pro.bakoai.apipvittransaction.mappers;

import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.entities.RepatriationInternalFees;
import pro.bakoai.apipvittransaction.services.fees.airtel.CommissionCreated;

@Service
public class RepatriationInternalFeesMapper {


    public RepatriationInternalFees toRepatriationInternalFees(CommissionCreated commission) {
        if (commission == null) {
            return null;
        }


        return RepatriationInternalFees.builder()
                .reference(commission.getCommissionReference())
                .transactionDate(commission.getCommissionDate())
                .amount(commission.getCommissionAmount())
                .currency(commission.getCommissionCurrency())
                .operation(commission.getOperation())
                .operator(commission.getOperator())
                .phoneNumber(commission.getPhoneNumber())
                .success(commission.isSuccess())
                .build();

    }
}
