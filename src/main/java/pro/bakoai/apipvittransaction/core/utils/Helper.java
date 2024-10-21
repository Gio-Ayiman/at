package pro.bakoai.apipvittransaction.core.utils;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.catalina.core.ApplicationContext;
import org.apache.commons.codec.binary.Base64;
import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.consts.Message;
import pro.bakoai.apipvittransaction.entities.*;
import pro.bakoai.apipvittransaction.enums.*;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.repositories.TransactionRepository;
import pro.bakoai.apipvittransaction.services.FeeScheduleService;

import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

@Component
@Slf4j
@RequiredArgsConstructor
public class Helper {
    private final TransactionRepository transactionRepository;
    private final FeeScheduleService feeScheduleService;
    private static final int DIX = 10;
    private static final int CENT = 100;
    private static final int MILLE = 1000;
    private static final int DIX_MILLE = 10000;
    private static final int CENT_MILLE = 100000;

    public static Double feesCalculation(List<? extends FeeSchedule> feeSchedules, Double amount) {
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

    public static Double repatriationFeesCalculation(List<? extends RepatriationFeeSchedules> feeSchedules, Double amount) {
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

    public static boolean isBetween(Double amount, Double min, Double max) {
        return (amount >= min && amount <= max);
    }

    public static Double rateCalculation(Double amount, Double rate) {
        log.info("rate {}", rate);
        return (amount * rate) / 100;
    }

    public static String generateUniqueTransRef(String codeTransaction, Long number) {
        LocalDate now = LocalDate.now();
        String ref = generateRef(number);

        return codeTransaction
                .concat(DateUtils.toLocalDateOfPattern(now, DateTimeFormatterPattern.ddMMYY))
                .concat(ref);
    }

    public static String generateUniqueRequestReference(Long number) {
        LocalDate now = LocalDate.now();
        String ref = generateRef(number);

        return Const.REF_CODE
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

    public static String normalizeGabonPhoneNumber(String phoneNumber) {
        if (phoneNumber.startsWith("0")) {
            return "241" + phoneNumber.substring(1);
        } else if (!phoneNumber.startsWith("241")) {
            return "241" + phoneNumber;
        }

        return phoneNumber;
    }


    public Long getNextValTransactionSeq() {
        return transactionRepository.findNextTransactionRefSeq();
    }

    public String generateOperatorReferenceId(AbstractTransaction transaction) {
        Long nextValSeq = getNextValTransactionSeq();

        String codeTransaction = transaction.getOperation()
                .equals(TransactionOperation.PAYMENT) ? Const.PAYMENT_CODE
                : transaction.getOperation().equals(TransactionOperation.GIVE_CHANGE) ? Const.GIVE_CHANGE_CODE : "";

        return Helper.generateUniqueTransRef(codeTransaction, nextValSeq);
    }

    public static String generateOperatorReferenceId(AbstractTransaction transaction, Long nextValSeq) {
        String codeTransaction = transaction.getOperation()
                .equals(TransactionOperation.PAYMENT) ? Const.PAYMENT_CODE
                : transaction.getOperation().equals(TransactionOperation.GIVE_CHANGE) ? Const.GIVE_CHANGE_CODE : "";

        return Helper.generateUniqueTransRef(codeTransaction, nextValSeq);
    }

    public Double calculateFees(AbstractTransaction transaction, AccountOperation accountOperation) {
        return feeScheduleService.feesCalculation(accountOperation, transaction.getOperation(), transaction.getOperator(), transaction.getAmount());
    }

    public Double calculateOperatorFees(AbstractTransaction transaction) {
        return feeScheduleService.operatorFeesScheduleCalculation(transaction.getOperation(), transaction.getOperator(), transaction.getAmount());
    }

    public Double calculateFees(AbstractTransaction transaction, AccountOperation accountOperation, Operator operator) {
        return feeScheduleService.feesCalculation(accountOperation, transaction.getOperation(), operator, transaction.getAmount());
    }

    public Double calculateFinalAmount(AbstractTransaction transaction, Double fees) {
        return transaction.getCharge().equals(TransactionCharge.CUSTOMER) ?
                (transaction.getOperation().equals(TransactionOperation.PAYMENT) ? transaction.getAmount() + fees : transaction.getOperation().equals(TransactionOperation.GIVE_CHANGE) ? transaction.getAmount() - fees : transaction.getAmount())
                : transaction.getAmount();
    }


    public static Operator getGabonRightOperator(String customerAccountNumber) {
        if (customerAccountNumber.startsWith("077") || customerAccountNumber.startsWith("076") ||
                customerAccountNumber.startsWith("074")) {
            return Operator.AIRTEL_MONEY;
        } else if (customerAccountNumber.startsWith("065") || customerAccountNumber.startsWith("060")
                || customerAccountNumber.startsWith("062")|| customerAccountNumber.startsWith("066")) {
            return Operator.MOOV_MONEY;
        }

        return Operator.UNKNOWN;
    }

    public static int countLeadingR(String reference) {
        int count = 0;
        for (int i = 0; i < reference.length(); i++) {
            if (reference.charAt(i) == 'R') {
                count++;
            } else {
                break;
            }
        }
        return count;
    }

    public static String getTransactionTestMessage(TransactionTest saved, AccountOperation accountOperation) {
        String nickname = accountOperation.getMerchant().getNickname();

        if (saved.getStatus().equals(TransactionStatus.SUCCESS)) {
            if (saved.getOperation().equals(TransactionOperation.PAYMENT)) {
                return String.format(Message.SMS_PAYMENT, saved.getAmount(), saved.getTransactionId(), nickname, saved.getFees(), 0);
            } else {
                return String.format(Message.SMS_GIVE_CHANGE, saved.getAmount(), saved.getMsisdn(), accountOperation.getBalance());
            }
        } else {
            return  "Transaction échouée";
        }
    }


}
