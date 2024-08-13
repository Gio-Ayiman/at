package pro.bakoai.apipvittransaction.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class ValidationTransactionUrlRequest {

    @NotNull(message = "url_key is required")
    @JsonProperty(value = "url_key")
    private String urlKey;

    @Size(max = 23, message = "")
    @JsonProperty(value = "client_account_number")
    @NotNull(message = "client_account_number is required")
    private String customerAccountNumber;

    @NotNull(message = "operatorCode is required")
    private String operatorCode;
}
