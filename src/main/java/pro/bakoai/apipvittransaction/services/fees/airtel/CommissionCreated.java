package pro.bakoai.apipvittransaction.services.fees.airtel;

import lombok.Builder;
import lombok.Data;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;

import java.time.LocalDateTime;

@Data
@Builder
public class CommissionCreated {
    private String commissionReference;
    private LocalDateTime commissionDate;
    private Double commissionAmount;
    private String commissionCurrency;
    private TransactionOperation operation;
    private Operator operator;
    private String phoneNumber;
    private boolean success;
}
