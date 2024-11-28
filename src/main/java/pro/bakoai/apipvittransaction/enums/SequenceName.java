package pro.bakoai.apipvittransaction.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum SequenceName {
    TRANSACTION_REF_SEQ("transaction_ref_seq");
    private final String value;
}
