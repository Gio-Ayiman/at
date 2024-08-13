package pro.bakoai.apipvittransaction.entities;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class CallbackResponse {
    private int responseCode;
    private String transactionId;
}
