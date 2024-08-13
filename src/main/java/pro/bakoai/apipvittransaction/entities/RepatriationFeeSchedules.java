package pro.bakoai.apipvittransaction.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "REPATRIATION_FEE_SCHEDULES")
public class RepatriationFeeSchedules {
    @Id
    private Long id;
    @Column(name = "MIN")
    private Double min;
    @Column(name = "MAX")
    private Double max;
    @Column(name = "FIXED_PART")
    private Double fixedPart;
    @Column(name = "VARIABLE_PART")
    private Double variablePart;
    @Column(name = "VARIABLE_PART_CAP")
    private Double variablePartCap;
    @Column(name = "ACTIVE")
    private boolean active;
    @Column(name = "REPATRIATION_ACCOUNT_TYPE_ID")
    private Long repatriationAccountTypeId;
    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;
    @Column(name = "UPDATED_AT")
    private LocalDateTime updatedAt;
}
