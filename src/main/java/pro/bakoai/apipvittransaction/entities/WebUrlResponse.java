package pro.bakoai.apipvittransaction.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class WebUrlResponse {
    private String url;
    private String merchantReferenceId;
    private TransactionStatus status;
    private Integer statusCode;
}
