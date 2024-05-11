package pro.bakoai.apipvittransaction.entities;

import lombok.*;
import pro.bakoai.apipvittransaction.enums.Operator;

@Getter
@Setter
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class TransactionUrlResponse {
    private String urlKey;
    private String referenceId;
    private Operator operator;
    private Double amount;
    private Double finalAmount;
    private String currency;
    private Double fees;
}
