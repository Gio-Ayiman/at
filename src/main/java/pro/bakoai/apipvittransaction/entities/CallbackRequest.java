package pro.bakoai.apipvittransaction.entities;

import lombok.*;
import org.springframework.http.MediaType;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class CallbackRequest {
    private String transactionId;
    private String merchantReferenceId;
    private String status;
    private Double amount;
    private String customerID;
    private Double fees;
    private Double totalAmount;
    private String chargeOwner;
    private String freeInfo;
    private TransactionOperation transactionOperation;
    private int code;
    private String url;
    private String callbackMediaType;
    private pro.bakoai.apipvittransaction.enums.Operator operator;
}
