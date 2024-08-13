package pro.bakoai.apipvittransaction.entities;

import jakarta.persistence.*;
import lombok.*;
import pro.bakoai.apipvittransaction.entities.request.RepatriationAccountType;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
@Table(name = "REPATRIATION_ACCOUNTS")
public class RepatriationAccount {

    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "CODE")
    private String code;

    @Column(name = "NAME")
    private String name;

    @Column(name = "ACTIVE")
    private boolean active;

    @Column(name = "ACCOUNT_NUMBER")
    private String accountNumber;

    @Column(name = "RAPATRIATION_ACCOUNT_ID")
    private Long rapatriationAccountId;

    @Column(name = "MERCHANT_ACCOUNT_ID")
    private Long merchantAccountId;

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

    @Column(name = "UPDATED_AT")
    private LocalDateTime updatedAt;

    @Column(name = "UUID")
    private UUID uuid;

    @Column(name = "MODE")
    private String mode;

    @ManyToOne
    @JoinColumn(name = "REPATRIATION_ACCOUNT_TYPE_ID", referencedColumnName = "ID")
    private RepatriationAccountType repatriationAccountType;

}
