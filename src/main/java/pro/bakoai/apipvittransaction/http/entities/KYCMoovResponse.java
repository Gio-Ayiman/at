package pro.bakoai.apipvittransaction.http.entities;

import lombok.*;

import java.time.LocalDate;
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class KYCMoovResponse {
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String country;
    private String phoneNumber;
    private boolean isBlocked;
}
