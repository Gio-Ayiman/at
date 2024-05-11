package pro.bakoai.apipvittransaction.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import pro.bakoai.apipvittransaction.enums.*;

import java.time.LocalDateTime;

@MappedSuperclass
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public abstract class AbstractTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    protected Long id;

    @CreationTimestamp
    @Column(name = "CREATED_AT")
    protected LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "UPDATED_AT")
    protected LocalDateTime updatedAt;

    @Column(name = "CREATED_BY")
    protected String createdBy;

    @Column(name = "UPDATED_BY")
    protected String updatedBy;

    @Column(name = "IS_DELETED")
    protected Boolean isDeleted;

    @Column(name = "REFERENCE_ID", nullable = false)
    protected String referenceId;

    @Column(name = "AMOUNT", nullable = false)
    protected Double amount;

    @Column(name = "MSISDN", nullable = false)
    protected String msisdn;

    @Column(name = "TRANSACTION_ID", nullable = false)
    protected String transactionId;

    @Column(name = "OPERATOR_TRANSACTION_ID", nullable = false)
    protected String operatorTransactionId;

    @Column(name = "CURRENCY", nullable = false)
    protected String currency;

    @Column(name = "COUNTRY", nullable = false)
    protected String country;

    @Column(name = "AGENT")
    protected String agent;

    @Column(name = "CALLBACK_URL_CODE")
    protected String callbackUrl;

    @Column(name = "FAILED_REDIRECTION_URL_CODE")
    protected String failedRedirectionUrl;

    @Column(name = "REDIRECTION_URL_CODE")
    protected String redirectionUrl;

    @Column(name = "FEES")
    protected Double fees;

    @Column(name = "FREE_INFO")
    protected String freeInfo;

    @Column(name = "OPERATION_ACCOUNT", nullable = false)
    protected String operationAccount;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false)
    protected TransactionStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name = "TYPE")
    protected TransactionType type;

    @Enumerated(EnumType.STRING)
    @Column(name = "OPERATOR")
    protected Operator operator;

    @Enumerated(EnumType.STRING)
    @Column(name = "OPERATION")
    protected TransactionOperation operation;

    @Enumerated(EnumType.STRING)
    @Column(name = "CHARGE", nullable = false)
    protected TransactionCharge charge;

    @Enumerated(EnumType.STRING)
    @Column(name = "SERVICE", nullable = false)
    protected Service service;

    @Column(name = "URL_KEY")
    protected String urlKey;

    @Column(name = "EXPIRES_AT")
    protected LocalDateTime expiresAt;
}
