package pro.bakoai.apipvittransaction.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@Entity
@SuperBuilder
@ToString
@AllArgsConstructor
@Table(name = "TRANSACTION_HISTORY")
public class TransactionHistory extends AbstractTransaction {
}
