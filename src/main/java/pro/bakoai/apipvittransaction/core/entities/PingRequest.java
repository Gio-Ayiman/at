package pro.bakoai.apipvittransaction.core.entities;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString @Builder
public class PingRequest {
    @NotNull(message = "Please enter the pingId")
    private Long pingId;
}
