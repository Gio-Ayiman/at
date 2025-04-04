package pro.bakoai.apipvittransaction.entities;

import jakarta.persistence.Column;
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
@NoArgsConstructor
@Table(name = "TRANSACTION")
public class TransactionFinal extends AbstractTransaction {
    @Column(name = "ARCHIVED_HISTORY")
    private boolean archivedHistory;
}
