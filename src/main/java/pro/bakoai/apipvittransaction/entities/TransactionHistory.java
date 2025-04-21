package pro.bakoai.apipvittransaction.entities;

import jakarta.persistence.Column;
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
@NoArgsConstructor
@Table(name = "TRANSACTION_HISTORY")
public class TransactionHistory extends AbstractTransaction {

    @Column
    private boolean archived;
}
