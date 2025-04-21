package pro.bakoai.apipvittransaction.entities;

import jakarta.persistence.*;
import lombok.*;
import pro.bakoai.apipvittransaction.entities.request.RepatriationAccountType;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "SYSTEM_ACCOUNTS")
public class SystemAccount {
    @Id
    private Long id;

    private String code;
    private String name;
    private String description;

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

    @Column(name = "UPDATED_AT")
    private LocalDateTime updatedAt;

    private Double balance;

    @Column(name = "BALANCE_THRESHOLD")
    private Double balanceThreshold;

    @Column(name = "ALLOW_AUTO_REPATRIATION")
    private boolean allowAutoRepatriation;

    @Column(name = "REPATRIATION_ACCOUNT_NUMBER")
    private String repatriationAccountNumber;

    @ManyToOne
    @JoinColumn(name = "REPATRIATION_ACCOUNT_TYPE_ID", referencedColumnName = "ID")
    private RepatriationAccountType repatriationAccountType;

    @ManyToOne
    @JoinColumn(
            name = "SYSTEM_ACCOUNT_CATEGORY_ID",
            referencedColumnName = "ID"
    )
    private SystemAccountCategory systemAccountCategory;


    @ManyToOne
    @JoinColumn(name = "operator_type_transaction_id", referencedColumnName = "id")
    private OperatorTypeTransaction operatorTypeTransaction;
}
