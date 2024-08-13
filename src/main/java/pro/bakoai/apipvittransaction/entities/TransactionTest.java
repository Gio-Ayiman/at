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
@Table(name = "TRANSACTION_TEST")
public class TransactionTest extends AbstractTransaction{
    @Column(name = "RESPONSE_CODE")
    private Integer responseCode;

    @Column(name = "MERCHANT_RESPONSE_CODE")
    private Integer merchantResponseCode;
}



