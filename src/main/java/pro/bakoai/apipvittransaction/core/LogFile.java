package pro.bakoai.apipvittransaction.core;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum LogFile {
    BALANCE_LOG_FILE("logs", "balance", "balance",  "log"),
    SYSTEM_ACCOUNT_BALANCE_LOG_FILE("logs", "system", "system_accounts_balance",  "log");

    private final String parentDir;
    private final String subDir;
    private final String filePrefix;
    private final String ext;
}
