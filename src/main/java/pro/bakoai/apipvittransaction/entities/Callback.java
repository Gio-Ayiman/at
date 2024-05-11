package pro.bakoai.apipvittransaction.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
@Table(name = "CALLBACK")
public class Callback {
    @Id
    private Long id;

    @Column(name = "STATUS_CODE")
    private String statusCode;

    @Column(name = "CODE")
    private String code;

    @Column(name = "AIRTEL_MONEY_ID")
    private String airtelMoneyId;

    @Column(name = "REFERENCE_ID")
    private String referenceId;

    @Column(name = "MESSAGE")
    private String message;
}
