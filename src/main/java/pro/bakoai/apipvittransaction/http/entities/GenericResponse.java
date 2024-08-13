package pro.bakoai.apipvittransaction.http.entities;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.SuperBuilder;

@ToString
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public abstract class GenericResponse {
    @Schema(name = "status", description = "Status of the visaResponse", example = "SUCCESS, FAILED, PENDING")
    protected GenericResponseStatus status;
}
