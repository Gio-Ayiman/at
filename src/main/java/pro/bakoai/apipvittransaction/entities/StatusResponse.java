package pro.bakoai.apipvittransaction.entities;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class StatusResponse {
    private String status;
    private int statusCode;
    private String info;
    private String description;
    private String operatorReference;
    private String visaReference;
    private String amount;
}
