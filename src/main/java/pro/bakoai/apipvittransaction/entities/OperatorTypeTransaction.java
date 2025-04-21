package pro.bakoai.apipvittransaction.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "operator_type_transaction")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class OperatorTypeTransaction {
    @Id
    private Long id;

    @ManyToOne
    @JoinColumn(name = "OPERATOR_ID", referencedColumnName = "ID")
    private Operator operator;

    @ManyToOne
    @JoinColumn(name = "TYPE_TRANSACTION_ID", referencedColumnName = "ID")
    private TypeTransaction typeTransaction;

    private boolean active;

}
