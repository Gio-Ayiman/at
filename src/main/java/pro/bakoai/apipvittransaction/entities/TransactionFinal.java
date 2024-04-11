package pro.bakoai.apipvittransaction.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import pro.bakoai.apipvittransaction.enums.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "TBL_TRANSACTION")
public class TransactionFinal {
    @Id
    protected Long id;

    @Column(name = "CREATED_AT")
    protected LocalDateTime createdAt;

    @Column(name = "UPDATED_AT")
    protected LocalDateTime updatedAt;

    @Column(name = "CREATED_BY")
    protected String createdBy;

    @Column(name = "UPDATED_BY")
    protected String updatedBy;

    @Column(name = "IS_DELETED")
    protected Boolean isDeleted;

    @Column(name = "REFERENCE_ID", nullable = false)
    private String referenceId;

    @Column(name = "AMOUNT", nullable = false)
    private Double amount;

    @Column(name = "MSISDN", nullable = false)
    private String msisdn;

    @Column(name = "TRANSACTION_ID", nullable = false)
    private String transactionId;

    @Column(name = "CURRENCY", nullable = false)
    private String currency;

    @Column(name = "COUNTRY", nullable = false)
    private String country;

    @Column(name = "AGENT")
    private String agent;

    @Column(name = "CALLBACK_URL")
    private Long callbackUrl;

    @Column(name = "FAILED_REDIRECTION_URL")
    private Long failedRedirectionUrl;

    @Column(name = "REDIRECTION_URL")
    private Long redirectionUrl;

    @Column(name = "FEES")
    private Double fees;

    @Column(name = "FREE_INFO")
    private String freeInfo;

    @Column(name = "OPERATION_ACCOUNT", nullable = false)
    private String operationAccount;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false)
    private TransactionStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name = "TYPE")
    private TransactionType type;

    @Enumerated(EnumType.STRING)
    @Column(name = "OPERATOR")
    private Operator operator;

    @Enumerated(EnumType.STRING)
    @Column(name = "OPERATION")
    private TransactionOperation operation;

    @Enumerated(EnumType.STRING)
    @Column(name = "CHARGE", nullable = false)
    private TransactionCharge charge;
}
