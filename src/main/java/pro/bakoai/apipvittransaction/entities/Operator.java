package pro.bakoai.apipvittransaction.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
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
@Table(name = "OPERATORS")
public class Operator {
    @Id
    private Long id;

    @Column(name = "SLUG")
    private String code;

    @Column(name = "ACTIVE")
    private boolean active;
}
