package pro.bakoai.apipvittransaction.entities.request;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class TransactionAirtelResponse {
    private String status;
    private String message;
    private boolean success;
    private String referenceId;
}
