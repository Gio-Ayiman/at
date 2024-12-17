package pro.bakoai.apipvittransaction.http.entities;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;

@ToString
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GenericResponseStatus {
    @Schema(name = "statusCode", description = "Status code of the visaResponse", examples = {"200", "400", "401", "403", "404", "500"})
    private Integer statusCode;

    @Schema(name = "isSuccess", description = "Boolean value indicating if the request was successful", examples = {"true", "false"})
    private Boolean isSuccess;

    @Schema(name = "message", description = "Message", example = "Transaction successful")
    private String message;

    private TransactionStatus status;
}
