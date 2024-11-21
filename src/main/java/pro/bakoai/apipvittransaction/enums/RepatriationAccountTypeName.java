package pro.bakoai.apipvittransaction.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum RepatriationAccountTypeName {
    MOOV_MERCHANT("MOOV MARCHAND"),
    MOOV_CLIENT("MOOV CLIENT"),
    AIRTEL_MERCHANT("AIRTEL MARCHAND"),
    AIRTEL_CLIENT("AIRTEL CLIENT");
    private final String value;
}
