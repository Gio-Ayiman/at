package pro.bakoai.apipvittransaction.enums;

public enum TransactionOperation {
    PAYMENT,
    GIVE_CHANGE,
    MTS,
    PHYSICAL_PAYMENT;


    public static String getReadableFrenchName(TransactionOperation op) {
        return switch (op) {
            case PAYMENT -> "PAIEMENT";
            case GIVE_CHANGE -> "RENDU_MONNAIE";
            case MTS -> "MTS";
            case PHYSICAL_PAYMENT -> "PAIEMENT_PHYSIQUE";
        };
    }
}
