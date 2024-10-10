package pro.bakoai.apipvittransaction.entities;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class TransactionInstantResponse {
    @Schema(description = "Transaction status", example = "SUCCESS")
    private TransactionStatus status;

    @Schema(description = "Transaction message", example = "Transaction success")
    private String message;

    @Schema(description = "Transaction reference", example = "REFX120239093")
    private String referenceId;

    @Schema(description = "Operation account", example = "OP-001XL")
    private String operationAccount;

    @Schema(description = "Operator", example = "AIRTEL_MONEY")
    private Operator operator;

    private String internalReferenceId;

    @JsonProperty(value = "status_code")
    @Schema(description = "Transaction status_code", example = "200")
    private int code;
}
