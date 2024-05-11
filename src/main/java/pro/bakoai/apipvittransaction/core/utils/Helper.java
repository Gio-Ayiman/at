package pro.bakoai.apipvittransaction.core.utils;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.binary.Base64;
import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.entities.FeeSchedule;

import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

@Component
@Slf4j
public class Helper {
    private static final int DIX = 10;
    private static final int CENT = 100;
    private static final int MILLE = 1000;
    private static final int DIX_MILLE = 10000;
    private static final int CENT_MILLE = 100000;

    public Double feesCalculation(List<FeeSchedule> feeSchedules, Double amount) {
        feeSchedules.forEach(schedule -> log.info("{}", schedule));

        AtomicReference<Double> fees = new AtomicReference<>(0.0);

        feeSchedules.forEach(schedule -> {
            if (isBetween(amount, schedule.getMin(), schedule.getMax())) {
                double fee = rateCalculation(amount, schedule.getVariablePart()) + schedule.getFixedPart();

                if (fee > schedule.getCap()) {
                    fees.updateAndGet(v -> v + schedule.getCap());
                } else {
                    fees.updateAndGet(v -> v + fee);
                }
            }
        });

        return fees.get();
    }

    public boolean isBetween(Double amount, Double min, Double max) {
        return (amount >= min && amount <= max);
    }

    public Double rateCalculation(Double amount, Double rate) {
        log.info("rate {}", rate);
        return (amount * rate) / 100;
    }

    public static String generateUniqueTransRef(String codeTransaction, Long number) {
        LocalDate now = LocalDate.now();
        String ref = generateRef(number);

        return Const.TRANSACTION_CODE.concat(codeTransaction)
                .concat(DateUtils.toLocalDateOfPattern(now, DateTimeFormatterPattern.ddMMYY))
                .concat(ref);
    }

    public static String generateUniqueTransUrlRef(String accountOperationCode, Long number) {
        LocalDate now = LocalDate.now();
        String ref = generateRef(number);

        return accountOperationCode
                .concat(DateUtils.toLocalDateOfPattern(now, DateTimeFormatterPattern.ddMMYY))
                .concat(ref);
    }

    public static String generateRef(Long number) {
        if (number < DIX) return "00000" + number;
        if (number < CENT) return "0000" + number;
        if (number < MILLE) return "000" + number;
        if (number < DIX_MILLE) return "00" + number;
        if (number < CENT_MILLE) return "0" + number;

        return String.valueOf(number);
    }



    public static String encodeBase64UrlSafe(String value) {
        return Base64.encodeBase64URLSafeString(value.getBytes());
    }

    public static String decodeBase64UrlSafe(String value) {
        return new String(Base64.decodeBase64(value));
    }


}
