package pro.bakoai.apipvittransaction.entities;

import jakarta.persistence.*;
import lombok.*;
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
@ToString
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

    @Column(name = "TRANSACTION_ID")
    protected String transactionId;

    protected String operatorTransactionId;

    protected String currency;

    protected String country;

    protected String agent;

    @Column(name = "CALLBACK_URL_CODE")
    protected String callbackUrlCode;

    @Column(name = "FAILED_REDIRECTION_URL_CODE")
    protected String failedRedirectionUrlCode;

    @Column(name = "REDIRECTION_URL_CODE")
    protected String redirectionUrlCode;

    @Column(name = "CALLBACK_URL")
    protected String callbackUrl;

    @Column(name = "FAILED_REDIRECTION_URL")
    protected String failedRedirectionUrl;

    @Column(name = "REDIRECTION_URL")
    protected String redirectionUrl;

    protected Double fees;

    @Column(name = "OPERATOR_FEES")
    protected Double opFees;

    @Column(name = "AMOUNT_REVERSED")
    protected Double amountReversed;

    @Column(name = "AMOUNT_SENT_TO_OPERATOR")
    protected Double amountSentToOperator;

    @Column(name = "OPERATOR_OWNER_CHARGE")
    protected TransactionCharge opCharge;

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

    @Column(name = "CALLBACK_CONTENT_TYPE")
    protected String callbackContentType;

    @Column(name = "VISA_REFERENCE")
    private String visaReference;

    @ManyToOne
    @JoinColumn(name = "ACCOUNT_OPERATION_ID", referencedColumnName = "ID")
    private AccountOperation accountOperation;

    @Column(name = "SMS")
    private String sms;
}
