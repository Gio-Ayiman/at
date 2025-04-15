package pro.bakoai.apipvittransaction.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.*;
import pro.bakoai.apipvittransaction.entities.request.RepatriationAccountType;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.repositories.OperatorFeeScheduleRepository;
import pro.bakoai.apipvittransaction.repositories.PhysicalFeeScheduleRepository;
import pro.bakoai.apipvittransaction.repositories.PvitFeeScheduleRepository;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class FeeScheduleService {
    private final PvitFeeScheduleRepository feeScheduleRepository;
    private final OperatorFeeScheduleRepository operatorFeeScheduleRepository;
    private final RepatriationFeeScheduleService repatriationFeeScheduleService;
    private final PhysicalFeeScheduleRepository physicalFeeScheduleRepository;

    public Double feesCalculation(AccountOperation accountOperation, TransactionOperation transactionType, Operator operator, Double amount) {
        log.info("feeCalculation({}, {}, {}, {})", accountOperation, transactionType, operator, amount);
        List<PVitFeeSchedule> feeSchedules = feeScheduleRepository.findAllByOperatorCodeAndTypeTransactionCodeAndOperationAccountId(operator.name(), transactionType.name(), accountOperation.getId());

        AtomicReference<Boolean> amountIsInSchedule = new AtomicReference<>(Boolean.FALSE);

        if (!feeSchedules.isEmpty()) {
            feeSchedules.forEach(feeSchedule -> {
                if (Helper.isBetween(amount, feeSchedule.getMin(), feeSchedule.getMax()))
                    amountIsInSchedule.updateAndGet(v -> Boolean.TRUE);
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
            if (feeSchedule.getTypeTransactionCode() != null && feeSchedule.getTypeTransactionId() == null)
                throw new UnprocessableOperationException(ErrorEnum.NULL_TRANSACTION_TYPE_IDENTIFIER);
            if (feeSchedule.getOperatorCode() != null && feeSchedule.getOperatorId() == null)
                throw new UnprocessableOperationException(ErrorEnum.NULL_OPERATOR_IDENTIFIER);

            if (!feeSchedule.getActive()) {
                throw new UnprocessableOperationException(ErrorEnum.FEES_SCHEDULE_NOT_ACTIVE);
            }
        });

        return Helper.feesCalculation(feeSchedules, amount);
    }

    public Double getMin(String operatorCode) {
        Optional<PVitFeeSchedule> feeSchedule = feeScheduleRepository.findAllByOperatorCode(operatorCode).stream().min(Comparator.comparingDouble(PVitFeeSchedule::getMin));

        if (feeSchedule.isPresent()) return feeSchedule.get().getMin();

        throw new UnprocessableOperationException(ErrorEnum.FEES_SCHEDULE_NOT_IMPLEMENTED);
    }

    public Double operatorFeesScheduleCalculation(TransactionOperation transactionType, Operator operator, Double amount) {
        log.info("feesOperatorCalculation({}, {}, {})", transactionType, operator, amount);

        List<OperatorFeeSchedule> feeSchedules = operatorFeeScheduleRepository.findAllByOperatorCodeAndTypeTransactionCode(operator.name(), transactionType.name());

        AtomicReference<Boolean> amountIsInSchedule = new AtomicReference<>(Boolean.FALSE);

        if (!feeSchedules.isEmpty()) {
            feeSchedules.forEach(feeSchedule -> {
                if (Helper.isBetween(amount, feeSchedule.getMin(), feeSchedule.getMax()))
                    amountIsInSchedule.updateAndGet(v -> Boolean.TRUE);
            });

            log.info("amount is in schedule {}", amountIsInSchedule.get());

            if (!amountIsInSchedule.get()) {
                throwErrorIfScheduleIsNotImplemented(feeSchedules, amount);
            }
        }

        feeSchedules.forEach(feeSchedule -> {
            if (feeSchedule.getOperatorCode() != null && feeSchedule.getOperatorId() == null)
                throw new UnprocessableOperationException(ErrorEnum.NULL_OPERATOR_IDENTIFIER);

            if (!feeSchedule.getActive()) {
                throw new UnprocessableOperationException(ErrorEnum.FEES_SCHEDULE_NOT_ACTIVE);
            }
        });

        return Helper.feesCalculation(feeSchedules, amount);

    }


    public Double repatriationFessScheduleCalculation(RepatriationAccountType repatriationAccountType, Double amount) {
        List<RepatriationFeeSchedules> feeSchedules = repatriationFeeScheduleService.findAllByRepatriationAccountType(repatriationAccountType);
        AtomicReference<Boolean> amountIsInSchedule = new AtomicReference<>(Boolean.FALSE);

        if (!feeSchedules.isEmpty()) {
            feeSchedules.forEach(feeSchedule -> {
                if (Helper.isBetween(amount, feeSchedule.getMin(), feeSchedule.getMax()))
                    amountIsInSchedule.updateAndGet(v -> Boolean.TRUE);
            });

            log.info("amount is in schedule {}", amountIsInSchedule.get());

            if (!amountIsInSchedule.get()) {
                throwErrorIfRepatriationScheduleIsNotImplemented(feeSchedules, amount);
            }
        }

        feeSchedules.forEach(feeSchedule -> {
            if (!feeSchedule.getActive()) {
                throw new UnprocessableOperationException(ErrorEnum.FEES_SCHEDULE_NOT_ACTIVE);
            }
        });

        return Helper.repatriationFeesCalculation(feeSchedules, amount);
    }

    public Double physicalFeeScheduleCalculation(AccountOperation accountOperation, TransactionOperation transactionType, Operator operator, Double amount) {
        List<PhysicalPaymentFeeSchedule> feeSchedules = physicalFeeScheduleRepository.findAllByOperatorCodeAndTypeTransactionCodeAndOperationAccountId(operator.name(), transactionType.name(), accountOperation.getId());

        AtomicReference<Boolean> amountIsInSchedule = new AtomicReference<>(Boolean.FALSE);

        if (!feeSchedules.isEmpty()) {
            feeSchedules.forEach(feeSchedule -> {
                if (Helper.isBetween(amount, feeSchedule.getMin(), feeSchedule.getMax()))
                    amountIsInSchedule.updateAndGet(v -> Boolean.TRUE);
            });

            log.info("amount is in schedule {}", amountIsInSchedule.get());

            if (!amountIsInSchedule.get()) {
                throwErrorIfScheduleIsNotImplemented(feeSchedules, amount);
            }
        }

        if (feeSchedules.isEmpty()) {
            feeSchedules = physicalFeeScheduleRepository.findAllByOperatorCodeAndTypeTransactionCode(operator.name(), transactionType.name());
            throwErrorIfScheduleIsNotImplemented(feeSchedules, amount);
        }


        feeSchedules.forEach(feeSchedule -> {
            if (feeSchedule.getTypeTransactionCode() != null && feeSchedule.getTypeTransactionId() == null)
                throw new UnprocessableOperationException(ErrorEnum.NULL_TRANSACTION_TYPE_IDENTIFIER);
            if (feeSchedule.getOperatorCode() != null && feeSchedule.getOperatorId() == null)
                throw new UnprocessableOperationException(ErrorEnum.NULL_OPERATOR_IDENTIFIER);

            if (!feeSchedule.getActive()) {
                throw new UnprocessableOperationException(ErrorEnum.FEES_SCHEDULE_NOT_ACTIVE);
            }
        });

        return Helper.feesCalculation(feeSchedules, amount);
    }

    private void throwErrorIfScheduleIsNotImplemented(List<? extends FeeSchedule> feeSchedules, Double amount) {
        AtomicReference<Boolean> isBetween = new AtomicReference<>(Boolean.FALSE);

        feeSchedules.forEach(feeSchedule -> {
            log.info("Amount {}, Min {}, Max {}", amount, feeSchedule.getMin(), feeSchedule.getMax());
            if (Helper.isBetween(amount, feeSchedule.getMin(), feeSchedule.getMax()))
                isBetween.updateAndGet(v -> Boolean.TRUE);
        });

        if (!isBetween.get())
            throw new UnprocessableOperationException(ErrorEnum.FEES_SCHEDULE_NOT_IMPLEMENTED, amount.toString());
    }

    private void throwErrorIfRepatriationScheduleIsNotImplemented(List<RepatriationFeeSchedules> feeSchedules, Double amount) {
        AtomicReference<Boolean> isBetween = new AtomicReference<>(Boolean.FALSE);

        feeSchedules.forEach(feeSchedule -> {
            log.info("Amount {}, Min {}, Max {}", amount, feeSchedule.getMin(), feeSchedule.getMax());
            if (Helper.isBetween(amount, feeSchedule.getMin(), feeSchedule.getMax()))
                isBetween.updateAndGet(v -> Boolean.TRUE);
        });

        if (!isBetween.get())
            throw new UnprocessableOperationException(ErrorEnum.FEES_SCHEDULE_NOT_IMPLEMENTED, amount.toString());
    }
}
