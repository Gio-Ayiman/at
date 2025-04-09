package pro.bakoai.apipvittransaction.http.entities;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TransactionVisaResponse {
    private String paymentLink;
    private String reference;
    private String operatorReference;
}
