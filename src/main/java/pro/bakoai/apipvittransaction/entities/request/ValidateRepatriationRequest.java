package pro.bakoai.apipvittransaction.entities.request;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ValidateRepatriationRequest {
    private String reference;
    private String transType;
}
