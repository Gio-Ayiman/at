package pro.bakoai.apipvittransaction.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum SequenceName {
    TRANSACTION_REF_SEQ("transaction_ref_seq"),
    TRANSACTION_URL_REF_SEQ("transaction_url_ref_seq"),
    REPATRIATION_REF_SEQ("repatriation_ref_seq");

    private final String value;
}
