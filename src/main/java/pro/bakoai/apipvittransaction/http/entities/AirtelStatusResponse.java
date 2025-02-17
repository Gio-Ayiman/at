package pro.bakoai.apipvittransaction.http.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AirtelStatusResponse {
    private String referenceId;
    private String message;
    private TransactionStatus status;
    private String realReferenceId;
}
