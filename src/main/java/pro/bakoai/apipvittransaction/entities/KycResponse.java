package pro.bakoai.apipvittransaction.entities;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class KycResponse {
    private String fullName;
    private String phoneNumber;
    private Boolean isActive;
}
