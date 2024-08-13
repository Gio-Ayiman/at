package pro.bakoai.apipvittransaction.entities.request;

import jakarta.persistence.*;
import lombok.*;
import pro.bakoai.apipvittransaction.entities.RepatriationOperation;
import pro.bakoai.apipvittransaction.entities.RepatriationOperator;

import java.time.LocalDateTime;

@Entity
@Table(name = "REPATRIATION_ACCOUNT_TYPES")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class RepatriationAccountType {
    @Id
    private Long id;

    @Column(name = "NAME")
    private String name;

    @Column(name = "MAX_PROCESSING_TIME")
    private Long maxProcessingTime;

    @Column(name = "MAX_AMOUNT_PER_TRANSACTION")
    private Double maxAmountPerTransaction;

    @Column(name = "MAX_AMOUNT_PER_DAY")
    private Double maxAmountPerDay;

    @Column(name = "MAX_AMOUNT_PER_WEEK")
    private Double maxAmountPerWeek;

    @Column(name = "MAX_AMOUNT_PER_MONTH")
    private Double maxAmountPerMonth;

    @Column(name = "ACTIVE")
    private boolean active;

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

    @Column(name = "UPDATED_AT")
    private LocalDateTime updatedAt;

    @Column(name = "AUTOMATABLE")
    private boolean auto;

    @Column(name = "ACCOUNT_NUMBER_MASK")
    private String accountNumberMask;

    @ManyToOne
    @JoinColumn(name = "REPATRIATION_OPERATION_ID", referencedColumnName = "ID")
    private RepatriationOperation repatriationOperation;

    @ManyToOne
    @JoinColumn(name = "REPATRIATION_OPERATOR_ID", referencedColumnName = "ID")
    private RepatriationOperator repatriationOperator;

    @Column(name = "IS_INSTANT")
    private boolean instant;
}
