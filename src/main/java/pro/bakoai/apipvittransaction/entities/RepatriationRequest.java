package pro.bakoai.apipvittransaction.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
@Table(name = "REPATRIATION_REQUESTS")
public class RepatriationRequest {
    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "REFERENCE")
    private String reference;

    @Column(name = "AMOUNT")
    private Double amount;

    @Column(name = "FEES")
    private Double fees;

    @Column(name = "REPATRIATION_ACCOUNT_ID")
    private Long repatriationAccountId;

    @Column(name = "OPERATION_ACCOUNT_ID")
    private Long operationAccountId;

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

    @Column(name = "UPDATED_AT")
    private LocalDateTime updatedAt;

    @Column(name = "UUID")
    private UUID uuid;

    @Column(name = "STATUS")
    private String status;

}
