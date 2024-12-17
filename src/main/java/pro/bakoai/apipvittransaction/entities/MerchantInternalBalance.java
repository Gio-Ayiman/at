package pro.bakoai.apipvittransaction.entities;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MerchantInternalBalance {
    private String accountHolder;
    private String accountNumber;
    private String accountType;
    private String accountName;
    private String accountStatus;
    private String currency;
    private double availableBalance;
    private double reservedBalance;
    private double unclearedBalance;
    private double currentBalance;
}
