package pro.bakoai.apipvittransaction.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "TYPE_TRANSACTIONS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class TypeTransaction {
    @Id
    private Long id;

    @Column(name = "NAME")
    private String name;

    @Column(name = "ACTIVE")
    private boolean isActive;

    @ManyToMany(mappedBy = "typeTransactions")
    private List<AccountOperation> accountOperations;

}
