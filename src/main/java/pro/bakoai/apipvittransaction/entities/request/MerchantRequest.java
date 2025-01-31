package pro.bakoai.apipvittransaction.entities.request;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class MerchantRequest {
    private String msisdn;
}
