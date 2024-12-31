package pro.bakoai.apipvittransaction.core;

import lombok.AllArgsConstructor;
import lombok.Getter;
import pro.bakoai.apipvittransaction.core.utils.DateTimeFormatterPattern;

import java.io.File;
import java.text.DateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Getter
@AllArgsConstructor
public enum LogFile {
    BALANCE_LOG_FILE("logs", "balance", "balance",  "log");

    private final String parentDir;
    private final String subDir;
    private final String filePrefix;
    private final String ext;


}
