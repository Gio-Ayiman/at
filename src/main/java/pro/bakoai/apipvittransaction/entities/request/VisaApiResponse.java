package pro.bakoai.apipvittransaction.entities.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Builder
public class VisaApiResponse {
    private int status;
    private VisaResponse visaResponse;
}
