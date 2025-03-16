package pro.bakoai.apipvittransaction.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class StatusResponse {
    private String status;
    private int statusCode;
    private String info;
    private String description;
    private String operatorReference;
    private String visaReference;
    private String amount;
    private String realReferenceId;
}
