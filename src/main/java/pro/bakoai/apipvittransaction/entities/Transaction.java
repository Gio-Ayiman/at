package pro.bakoai.apipvittransaction.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@Entity
@ToString(callSuper = true)
@SuperBuilder
@AllArgsConstructor
@Table(name = "TRANSACTION_EVENT")
public class Transaction extends AbstractTransaction {
}
