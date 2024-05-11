package pro.bakoai.apipvittransaction.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@Entity
@ToString
@SuperBuilder
@AllArgsConstructor
@Table(name = "TRANSACTION")
public class TransactionFinal extends AbstractTransaction {
}
