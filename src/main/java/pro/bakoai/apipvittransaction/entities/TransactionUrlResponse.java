package pro.bakoai.apipvittransaction.entities;

import lombok.*;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.Service;

@Getter
@Setter
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class TransactionUrlResponse {
    private String urlKey;
    private String referenceId;
    private Double amount;
    private String currency;
    private boolean isUsed;
    private boolean isOpened;
    private Service service;
    private String customerAccountNumber;
    private String callbackUrl;
    private String internalReference;
    private String merchantNickname;
    private boolean isTest;
    private String accountOperationCode;
    private String visaUrl;
}
