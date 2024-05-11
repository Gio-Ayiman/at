package pro.bakoai.apipvittransaction.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
@Table(name= "FEE_SCHEDULES")
public class FeeSchedule {
    @Id
    private Long id;
    @Column(name = "MIN")
    private Double min;

    @Column(name = "MAX")
    private Double max;

    @Column(name = "VARIABLE_PART_CAP")
    private Double cap;

    @Column(name = "FIXED_PART")
    private Double fixedPart;

    @Column(name = "VARIABLE_PART")
    private Double variablePart;

    @Column(name = "ACTIVE")
    private Boolean active;

    @Column(name = "OPERATOR_ID")
    private Long operatorId;

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

    @Column(name = "UPDATED_AT")
    private LocalDateTime updatedAt;

    @Column(name = "REPATRIATION_ACCOUNT_ID")
    private Long repatriationAccountId;

    @Column(name = "OPERATION_ACCOUNT_ID")
    private Long operationAccountId;

    @Column(name = "TYPE_TRANSACTION_ID")
    private Long typeTransactionId;

    @Column(name = "OPERATOR_CODE")
    private String operatorCode;

    @Column(name = "TYPE_TRANSACTION_CODE")
    private String typeTransactionCode;

}
