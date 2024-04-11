package pro.bakoai.apipvittransaction.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "TBL_ACCOUNT_OPERATION")
public class AccountOperation {
    @Id
    private Long id;
    private Double balance;
    @Column(name = "ACCOUNT_NUMBER")
    private String accountNumber;
}
