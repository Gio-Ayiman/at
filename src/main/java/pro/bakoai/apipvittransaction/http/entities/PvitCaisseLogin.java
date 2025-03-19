package pro.bakoai.apipvittransaction.http.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PvitCaisseLogin {
    private String login;
    private String password;
}
