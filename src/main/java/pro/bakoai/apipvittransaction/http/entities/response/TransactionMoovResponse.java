package pro.bakoai.apipvittransaction.http.entities.response;

import lombok.*;

@Getter
@Setter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class TransactionMoovResponse {
    private String message;
    private Integer code;
    private String status;
    private String transactionId;
    private String originatorTransactionId;
}
