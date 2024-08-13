package pro.bakoai.apipvittransaction.entities;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class CallbackObject {
    private String referenceId;
    private String sms;
    private String merchantReferenceId;
    private String realReferenceId;
    private String status;
}
