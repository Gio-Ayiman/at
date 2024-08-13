package pro.bakoai.apipvittransaction.entities.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class UpdateVisaStatusRequest {
    private String reference;
    private String referenceOperator;
}
