package pro.bakoai.apipvittransaction.core.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.logging.LogLevel;
import org.springframework.stereotype.Component;

import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;

@Component
@Slf4j
public class FileHelper {

    public void writeLogFileFromIpAddress(String content, String ipAddress, String fileName) {
        Path inputLogFile = Paths.get(fileName);

        try {
            if (!Files.exists(inputLogFile.getParent())) {
                Files.createDirectories(inputLogFile.getParent());
            }

            BufferedWriter writer = Files.newBufferedWriter(inputLogFile, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            writer.append(formatContent(LocalDateTime.now(), content, ipAddress, LogLevel.INFO));
            writer.close();
        } catch (Exception e) {
            log.error("Error while writing on file", e);
            throw new RuntimeException("Error while writing on file", e);
        }


    }

    public String formatContent(LocalDateTime date, String content, String ipAddress, LogLevel logLevel) {
        return "[" + DateUtils.toLocalDateTimeOfPattern(date, DateTimeFormatterPattern.dd_MM_yyy_HH_mm) + "] " + ipAddress + " " + logLevel + " " + content + "\n";
    }
}
