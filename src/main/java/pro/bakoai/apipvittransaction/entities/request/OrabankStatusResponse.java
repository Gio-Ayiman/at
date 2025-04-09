package pro.bakoai.apipvittransaction.entities.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrabankStatusResponse {
    private String reference;
    private String operatorReference;
    private String status;
}