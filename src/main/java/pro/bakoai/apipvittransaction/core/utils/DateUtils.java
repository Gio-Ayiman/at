package pro.bakoai.apipvittransaction.core.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateUtils {

    public static String toLocalDateTimeOfPattern(LocalDateTime localDateTime, DateTimeFormatterPattern pattern) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern.getPattern());
        return localDateTime.format(formatter);
    }

    public static String toLocalDateOfPattern(LocalDate localDate, DateTimeFormatterPattern pattern) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern.getPattern());
        return localDate.format(formatter);
    }
}
