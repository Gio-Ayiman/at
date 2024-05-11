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
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "OPERATION_ACCOUNTS")
public class AccountOperation {
    @Id
    private Long id;

    @Column(name = "BALANCE")
    private Double balance;

    @Column(name = "CODE")
    private String code;

    @Column(name = "ACTIVE")
    private Boolean isActive;

    @Column(name = "MERCHANT_ACCOUNT")
    private Long merchantAccount;

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

    @Column(name = "UPDATED_AT")
    private LocalDateTime updatedAt;

    @Column(name = "ENVIRONMENT")
    private String environment;

    @Column(name = "SECRET_KEY")
    private String secretKey;

}
