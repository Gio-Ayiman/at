package pro.bakoai.apipvittransaction.entities;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class FeesResponse {
    private Double fees;
    private Double finalAmount;
}
