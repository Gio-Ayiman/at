package pro.bakoai.apipvittransaction.http.entities;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class DisbursementResponse extends GenericResponse {
    @Schema(name = "referenceId", description = "The reference id of the transaction", example = "REFX123456789")
    private String referenceId;
}
