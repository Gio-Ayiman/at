package pro.bakoai.apipvittransaction.entities.request;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Builder
public class VisaResponse {
    private String status;
    private String info;
    private String email;
    private String merchantName;
    private String uniqueValue;
    private String description;
    private String customerName;
    private String referenceNo;
    private String currencyCode;
    private String amount;
    private String transactionId;
    private String approvalCode;
}
