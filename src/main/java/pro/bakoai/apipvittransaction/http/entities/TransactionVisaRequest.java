package pro.bakoai.apipvittransaction.http.entities;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TransactionVisaRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String currency;
    private Double amount;
    private String redirectUrl;
}
