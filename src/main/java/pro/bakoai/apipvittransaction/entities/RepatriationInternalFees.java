package pro.bakoai.apipvittransaction.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;

import java.time.LocalDateTime;

@Entity
@Table(name = "REPATRIATION_PVIT_FEES")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RepatriationInternalFees {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @CreationTimestamp
    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @Column(name = "REFERENCE")
    private String reference;

    @Column(name = "TRANSACTION_DATE")
    private LocalDateTime transactionDate;

    @Column(name = "AMOUNT")
    private Double amount;

    @Column(name = "CURRENCY")
    private String currency;

    @Column(name = "OPERATION")
    @Enumerated(EnumType.STRING)
    private TransactionOperation operation;

    @Column(name = "OPERATOR")
    @Enumerated(EnumType.STRING)
    private pro.bakoai.apipvittransaction.enums.Operator operator;

    @Column(name = "PHONE_NUMBER")
    private String phoneNumber;

    @Column(name = "IS_SUCCESS")
    private boolean success;
}
