package pro.bakoai.apipvittransaction.services.fees;

import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;

public interface CommissionProcessor {
    boolean supports(Operator operator);
    boolean supportsMethod(String method);
    void processCommission();
    void manualRepatriation(Long systemAccountId, Double amount);
    void updateAmbiguousCommission(String reference);
}
