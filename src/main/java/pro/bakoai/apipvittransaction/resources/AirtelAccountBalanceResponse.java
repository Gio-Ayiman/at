package pro.bakoai.apipvittransaction.resources;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class AirtelAccountBalanceResponse {
    private String amount;
    private String currency;
}
