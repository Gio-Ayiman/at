package pro.bakoai.apipvittransaction.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "OPERATION_ACCOUNTS")
public class AccountOperation {
    @Id
    private Long id;

    @Column(name = "BALANCE")
    private Double balance;

    @Column(name = "CODE")
    private String code;

    @Column(name = "ACTIVE")
    private Boolean isActive;

    @Column(name = "ENVIRONMENT")
    private String environment;

    /*@Column(name = "MERCHANT_ACCOUNT_ID")
    private Long merchantAccount;*/

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

    @Column(name = "UPDATED_AT")
    private LocalDateTime updatedAt;

    @Column(name = "SECRET_KEY")
    private String secretKey;

    @ManyToOne
    @JoinColumn(name = "REPATRIATION_ACCOUNT_ID", referencedColumnName = "ID")
    private RepatriationAccount repatriationAccount;

    @Column(name = "REPATRIATION_THRESHOLD_AMOUNT")
    private Double repatriationThresholdAmount;

    @Column(name = "MAX_BALANCE")
    private Double maxBalance;

    @Column(name = "HAS_AUTOMATABLE_REPATRIATION")
    private boolean autoRepatriation;

    @ManyToOne
    @JoinColumn(name = "MERCHANT_ACCOUNT_ID", referencedColumnName = "ID")
    private Merchant merchant;

    @Column(name = "REPATRIATION_MAX_AMOUNT_PER_DAY")
    private Double maxAmountRepatriationPerDay;

    @Column(name = "REPATRIATION_MAX_AMOUNT_PER_WEEK")
    private Double maxAmountRepatriationPerWeek;

    @Column(name = "REPATRIATION_MAX_AMOUNT_PER_MONTH")
    private Double maxAmountRepatriationPerMonth;

    @Column(name = "MERCHANT_ACCOUNT_NUMBER")
    private String merchantAccountNumber;

    @ManyToMany
    @JoinTable(
            name = "operation_account_type_transaction",
            joinColumns = @JoinColumn(name = "operation_account_id"),
            inverseJoinColumns = @JoinColumn(name = "type_transaction_id")
    )
    private List<TypeTransaction> typeTransactions;
}
