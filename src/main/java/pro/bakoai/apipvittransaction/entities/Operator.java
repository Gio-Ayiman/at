package pro.bakoai.apipvittransaction.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Getter
@Setter
@Entity
@ToString
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "OPERATORS")
public class Operator {
    @Id
    private Long id;

    @Column(name = "SLUG")
    private String code;

    @Column(name = "ACTIVE")
    private boolean active;

    @ManyToMany
    @JoinTable(
            name = "operation_account_type_transaction",
            joinColumns = @JoinColumn(name = "operation_account_id"),
            inverseJoinColumns = @JoinColumn(name = "type_transaction_id")
    )
    private List<TypeTransaction> typeTransactions;
}
