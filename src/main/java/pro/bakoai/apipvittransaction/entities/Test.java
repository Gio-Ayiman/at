package pro.bakoai.apipvittransaction.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Table(name = "TESTS")
public class Test {
    @Id
    private Long id;

    @Column(name = "NAME")
    private String name;

    @Column(name = "DESCRIPTION")
    private String description;

    @Column(name = "RESULT")
    private String result;

    @Column(name = "RESULT_CODE")
    private String resultCode;

    @Column(name = "TYPE_TRANSACTION_ID")
    private Long typeTransactionId;
}
