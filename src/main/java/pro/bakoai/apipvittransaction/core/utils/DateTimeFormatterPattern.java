package pro.bakoai.apipvittransaction.core.utils;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum DateTimeFormatterPattern {
    dd_MM_yyy_HH_mm("dd-MM-yyyy HH:mm:ss"),
    ddMMYYYY("ddMMYYYY"),
    ddMMYY("ddMMYY");

    private final String pattern;
}
