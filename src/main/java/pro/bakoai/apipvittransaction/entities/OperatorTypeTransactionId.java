package pro.bakoai.apipvittransaction.entities;

import jakarta.persistence.Embeddable;

@Embeddable
public class OperatorTypeTransactionId {
    private Long operatorId;
    private Long typeTransactionId;
}
