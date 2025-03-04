package pro.bakoai.apipvittransaction.services.fees;

import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;

public interface CommissionProcessor {
    boolean supports(Operator operator);
    boolean supportsMethod(String method);
    void processCommission(int limit, String phoneNumber, String type, TransactionOperation operation);
}
