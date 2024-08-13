package pro.bakoai.apipvittransaction.utils;

public class CurrencyUtil {

    public static final String CURRENCY_XAF = "XAF";
    public static final String CURRENCY_EUR = "EUR";
    public static final String CURRENCY_USD = "USD";

    public static String getByCountryCode(String countryCode) {
        return switch (countryCode) {
            case "FR" -> CURRENCY_EUR;
            case "US" -> CURRENCY_USD;
            default -> CURRENCY_XAF;
        };
    }
}
