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
    protected LocalDateTime createdAt;

    @UpdateTimestamp
    protected LocalDateTime updatedAt;

    protected String createdBy;

    protected String updatedBy;

    protected Boolean isDeleted;

    protected Double amount;

    protected String msisdn;

    protected String transactionId;

    protected String operatorTransactionId;

    protected String currency;

    protected String country;

    protected String agent;

    protected String callbackUrlCode;
    protected String callbackUrl;

    protected String failedRedirectionUrl;

    protected String redirectionUrl;

    protected Double fees;

    protected String freeInfo;

    protected String operationAccount;

    @Enumerated(EnumType.STRING)
    protected TransactionStatus status;

    @Enumerated(EnumType.STRING)
    protected TransactionType type;

    @Enumerated(EnumType.STRING)
    protected pro.bakoai.apipvittransaction.enums.Operator operator;

    @Enumerated(EnumType.STRING)
    protected TransactionOperation operation;

    @Enumerated(EnumType.STRING)
    protected TransactionCharge charge;

    @Enumerated(EnumType.STRING)
    protected Service service;

    protected String urlKey;

    protected LocalDateTime expiresAt;

    protected boolean isUsed;

    protected boolean isOpened;

    protected String callbackContentType;
    private String visaReference;
}
