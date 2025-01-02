package pro.bakoai.apipvittransaction.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.AbstractTransaction;
import pro.bakoai.apipvittransaction.entities.Transaction;
import pro.bakoai.apipvittransaction.entities.TransactionFinal;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
import pro.bakoai.apipvittransaction.event.MerchantCallbackEvent;
import pro.bakoai.apipvittransaction.http.services.AirtelService;
import pro.bakoai.apipvittransaction.http.services.MoovService;
import pro.bakoai.apipvittransaction.http.services.VisaService;
import pro.bakoai.apipvittransaction.mappers.TransactionMapper;
import pro.bakoai.apipvittransaction.repositories.TransactionFinalRepository;
import pro.bakoai.apipvittransaction.repositories.TransactionRepository;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class StatusService {
    private final AirtelService airtelService;
    private final MoovService moovService;
    private final VisaService visaService;
    private final Helper helper;
    private final TransactionRepository transactionRepository;
    private final AccountOperationService accountOperationService;
    private final TransactionFinalRepository transactionFinalRepository;
    private final TransactionMapper transactionMapper;
    private final ApplicationEventPublisher eventPublisher;

    public void refreshStatus(String operatorTransactionId) {
        log.info("### TransactionService.refreshStatus({})", operatorTransactionId);


        Optional<Transaction> transaction = transactionRepository.findByOperatorTransactionId(operatorTransactionId);

        if (transaction.isPresent()) {
            if (transaction.get().getStatus().equals(TransactionStatus.FAILED) || transaction.get().getStatus().equals(TransactionStatus.AMBIGUOUS) || transaction.get().getStatus().equals(TransactionStatus.PENDING)) {
                proceedStatus(transaction.get(), TransactionStatus.valueOf(getStatusFromOperatorStatus(transaction.get())));
            }
            return;
        }

        Optional<TransactionFinal> transactionFinal = transactionFinalRepository.findByOperatorTransactionId(operatorTransactionId);
        transactionFinal.ifPresent(value -> {
            if (value.getStatus().equals(TransactionStatus.FAILED) || value.getStatus().equals(TransactionStatus.AMBIGUOUS) || value.getStatus().equals(TransactionStatus.PENDING))
                proceedStatus(value, TransactionStatus.valueOf(getStatusFromOperatorStatus(value)));
        });
    }


    public void cronRefreshPendingStatus(int transactionLimit, int startMinutes, int endMinutes, TransactionStatus status) {
        log.info("#### StatusService.cronGetStatus({}, {}, {}, {}) ##########", transactionLimit, startMinutes, endMinutes, status);
        Pageable pageable = PageRequest.of(0, transactionLimit);

        log.info("startMinutes {}", LocalDateTime.now().minusMinutes(startMinutes).withNano(0));
        log.info("endMinutes {}", LocalDateTime.now().minusMinutes(endMinutes).withNano(0));


        List<Transaction> transactions = transactionRepository.findTransactionsWithinDateRange(Arrays.asList(TransactionStatus.PENDING, TransactionStatus.AMBIGUOUS),
                LocalDateTime.now().minusMinutes(startMinutes).withNano(0),
                LocalDateTime.now().minusMinutes(endMinutes).withNano(0),
                pageable);

        transactions.forEach(transaction ->
                proceedStatus(transaction, TransactionStatus.valueOf(getStatusFromOperatorStatus(transaction))));
    }

    public void cronCheckSuccessTransactionOnEventTable() {
        log.info("### cronCheckSuccessTransactionOnEventTable() ###");

        List<Transaction> transactions = transactionRepository.findAllByStatus(TransactionStatus.SUCCESS);

        transactions.forEach(this::moveAndDeleteTransaction);
    }


    private String getStatusFromOperatorStatus(AbstractTransaction transaction) {
        switch (transaction.getOperator()) {
            case AIRTEL_MONEY -> {
                return airtelService
                        .getAirtelStatus(transaction.getOperatorTransactionId(), transaction.getCountry(), transaction.getCurrency(), transaction.getOperation())
                        .getStatus()
                        .name();
            }
            case MOOV_MONEY -> {
                return moovService
                        .getStatus(transaction.getOperatorTransactionId(), Helper.generateUniqueRequestReference(helper.getNextValTransactionSeq()))
                        .getStatus();
            }
            case VISA_MASTERCARD -> {
                if (transaction.getVisaReference() == null) return "AMBIGUOUS";
                return visaService.getVisaStatus(transaction.getVisaReference()).getStatus();
            }

            default -> {
                return "AMBIGUOUS";
            }
        }
    }

    private void updateBalanceFromTransaction(AbstractTransaction transaction, TransactionStatus status) {
        /*if (status.equals(TransactionStatus.SUCCESS)) {
            Sens sens = null;

            if (transaction.getOperation().equals(TransactionOperation.PAYMENT)) {
                sens = Sens.CREDIT;
            } else if (transaction.getOperation().equals(TransactionOperation.GIVE_CHANGE)) {
                sens = Sens.DEBIT;
            }

            eventPublisher.publishEvent(new UpdateBalanceEvent(this, transaction.getAccountOperation(), transaction.getAmountReversed(), sens, transaction.isMerchantFinalTransaction()));
        }*/

    }

    private void proceedStatus(AbstractTransaction transaction, TransactionStatus status) {
        log.info("proceedStatus({}, {})", transaction.getOperatorTransactionId(), status);
        if (transaction.getOperation().equals(TransactionOperation.GIVE_CHANGE)) {
            if (transaction.getStatus().equals(TransactionStatus.FAILED) && status.equals(TransactionStatus.SUCCESS)) {
                //TODO send notification email and whatsapp
            }

            if ((transaction.getStatus().equals(TransactionStatus.PENDING) || transaction.getStatus().equals(TransactionStatus.AMBIGUOUS) || transaction.getStatus().equals(TransactionStatus.FAILED)) && status.equals(TransactionStatus.FAILED)) {
                transaction.setStatus(status);

                if (transaction instanceof Transaction transaction1) {
                    moveAndDeleteTransaction(transaction1);
                }

                if (transaction instanceof TransactionFinal transactionFinal) {
                    transactionFinal.setStatus(status);
                    transactionFinalRepository.save(transactionFinal);
                }
            }

            if ((transaction.getStatus().equals(TransactionStatus.PENDING) || transaction.getStatus().equals(TransactionStatus.AMBIGUOUS) && (status.equals(TransactionStatus.FAILED) || status.equals(TransactionStatus.SUCCESS)))) {
                transaction.setStatus(status);

                /*if (status.equals(TransactionStatus.FAILED)) {
                    eventPublisher.publishEvent(new UpdateBalanceEvent(this, transaction.getAccountOperation(), transaction.getAmountReversed(), Sens.CREDIT, false));
                }*/

                if (transaction instanceof Transaction transaction1) {
                    moveAndDeleteTransaction(transaction1);
                }

                if (transaction instanceof TransactionFinal transactionFinal) {
                    transactionFinal.setStatus(status);
                    transactionFinalRepository.save(transactionFinal);
                }
            }
        }

        if ((transaction.getOperation().equals(TransactionOperation.PAYMENT) && !transaction.getStatus().equals(TransactionStatus.SUCCESS))) {
            transaction.setStatus(status);

            eventPublisher.publishEvent(new MerchantCallbackEvent(this, transaction.getOperatorTransactionId()));

            if (transaction instanceof Transaction transaction1) {
                transactionRepository.save(transaction1);
            }

            /*if (transaction instanceof TransactionFinal transactionFinal) {
                transactionFinal.setStatus(status);
                transactionFinal = transactionFinalRepository.save(transactionFinal);
                updateBalanceFromTransaction(transactionFinal, transactionFinal.getStatus());

                if (status.equals(TransactionStatus.SUCCESS))
                    eventPublisher.publishEvent(new RepatriationInitiatedEvent(this, transactionFinal.getAccountOperation().getCode(), transactionFinal.getAmountReversed(), transactionFinal.getOperatorTransactionId(), transaction.getAccountOperation().getBalance() - transactionFinal.getAmountReversed()));

                eventPublisher.publishEvent(new MerchantCallbackEvent(this, transactionFinal.getOperatorTransactionId()));
            }*/
        }
    }

    private void moveAndDeleteTransaction(Transaction transaction) {
       /* TransactionFinal transactionFinal = transactionMapper.toTransactionFinal(transaction);
        transactionFinalRepository.save(transactionFinal);
        transactionRepository.delete(transaction);*/
    }

    public TransactionStatus getStatus(String repatriationTransactionId, Operator operator, TransactionOperation operation) {
        switch (operator) {
            case AIRTEL_MONEY -> {
                return airtelService.getAirtelStatus(repatriationTransactionId, "GABON", "CFA", operation).getStatus();
            }
            case MOOV_MONEY -> {
                String reference = Helper.generateUniqueRequestReference(helper.getNextValTransactionSeq());
                return TransactionStatus.valueOf(moovService.getStatus(repatriationTransactionId, reference).getStatus());
            }
            default -> {
                log.error("error on get status unknown operator");
                throw new UnprocessableOperationException(ErrorEnum.OPERATOR_FEATURE_NOT_IMPLEMENTED);
            }
        }
    }

    public TransactionStatus getStatus(AbstractTransaction transaction) {
        switch (transaction.getOperator()) {
            case AIRTEL_MONEY -> {
                return airtelService.getAirtelStatus(transaction.getOperatorTransactionId(), transaction.getCountry(), transaction.getCurrency(), transaction.getOperation()).getStatus();
            }
            case MOOV_MONEY -> {
                String reference = Helper.generateUniqueRequestReference(helper.getNextValTransactionSeq());
                return TransactionStatus.valueOf(moovService.getStatus(transaction.getOperatorTransactionId(), reference).getStatus());
            }
            case VISA_MASTERCARD -> {
                if (transaction.getVisaReference() == null) return TransactionStatus.AMBIGUOUS;
                return TransactionStatus.valueOf(visaService.getVisaStatus(transaction.getVisaReference()).getStatus());
            }
            default -> {
                log.error("error on get status unknown operator");
                throw new UnprocessableOperationException(ErrorEnum.OPERATOR_FEATURE_NOT_IMPLEMENTED);
            }
        }
    }
}
