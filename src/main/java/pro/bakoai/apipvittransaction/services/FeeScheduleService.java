package pro.bakoai.apipvittransaction.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.AccountOperation;
import pro.bakoai.apipvittransaction.entities.FeeSchedule;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.repositories.FeeScheduleRepository;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class FeeScheduleService {
    private final FeeScheduleRepository feeScheduleRepository;
    private final Helper helper;

    public Double feesCalculation(AccountOperation accountOperation, TransactionOperation transactionType, Operator operator, Double amount) {


        List<FeeSchedule> feeSchedules = feeScheduleRepository.findAllByOperatorCodeAndTypeTransactionCodeAndOperationAccountId(operator.name(), transactionType.name(), accountOperation.getId());
        AtomicReference<Boolean> amountIsInSchedule = new AtomicReference<>(Boolean.FALSE);

        if (!feeSchedules.isEmpty()) {
            feeSchedules.forEach(feeSchedule -> {
                if (helper.isBetween(amount, feeSchedule.getMin(), feeSchedule.getMax())) amountIsInSchedule.updateAndGet(v -> Boolean.TRUE);
            });

            log.info("amount is in schedule {}", amountIsInSchedule.get());

            if (!amountIsInSchedule.get()) {
                throwErrorIfScheduleIsNotImplemented(feeSchedules, amount);
            }
        }

        if (feeSchedules.isEmpty()) {
            feeSchedules = feeScheduleRepository.findAllByOperatorCodeAndTypeTransactionCode(operator.name(), transactionType.name());
            throwErrorIfScheduleIsNotImplemented(feeSchedules, amount);
        }


        feeSchedules.forEach(feeSchedule -> {
            if (feeSchedule.getTypeTransactionCode() != null && feeSchedule.getTypeTransactionId() == null) throw new UnprocessableOperationException(ErrorEnum.NULL_TRANSACTION_TYPE_IDENTIFIER);
            if (feeSchedule.getOperatorCode() != null && feeSchedule.getOperatorId() == null) throw new UnprocessableOperationException(ErrorEnum.NULL_TRANSACTION_TYPE_IDENTIFIER);
        });

        return helper.feesCalculation(feeSchedules, amount);
    }

    private void throwErrorIfScheduleIsNotImplemented(List<FeeSchedule> feeSchedules, Double amount) {
        AtomicReference<Boolean> isBetween = new AtomicReference<>(Boolean.FALSE);

        feeSchedules.forEach(feeSchedule -> {
            log.info("Amount {}, Min {}, Max {}", amount, feeSchedule.getMin(), feeSchedule.getMax());
            if (helper.isBetween(amount, feeSchedule.getMin(), feeSchedule.getMax())) isBetween.updateAndGet(v -> Boolean.TRUE);
        });

        if (!isBetween.get()) throw new  UnprocessableOperationException(ErrorEnum.FEES_SCHEDULE_NOT_IMPLEMENTED, amount.toString());
    }
}
