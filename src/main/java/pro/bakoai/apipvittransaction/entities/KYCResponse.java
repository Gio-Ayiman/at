package pro.bakoai.apipvittransaction.entities;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class KYCResponse {
    @Schema(name = "firstName", description = "First name of the user", example = "John")
    private String firstName;

    @Schema(name = "lastName", description = "Last name of the user", example = "Doe")
    private String lastName;

    @Schema(name = "isBlocked", description = "Is the user blocked", example = "false")
    private Boolean isBlocked;

    @Schema(name = "isPinSet", description = "Is the user pin set", example = "true")
    private Boolean isPinSet;

    @Schema(name = "phoneNumber", description = "Phone number of the user", example = "074****56")
    private String phoneNumber;

    @Schema(name = "message", description = "Message", example = "KYC successful")
    private String message;
}
