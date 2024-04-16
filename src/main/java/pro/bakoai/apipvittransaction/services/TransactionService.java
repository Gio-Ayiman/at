package pro.bakoai.apipvittransaction.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.exceptions.EntityNotFoundException;
import pro.bakoai.apipvittransaction.core.exceptions.ExistingTransactionReferenceException;
import pro.bakoai.apipvittransaction.core.exceptions.NullEntityException;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.entities.*;
import pro.bakoai.apipvittransaction.entities.request.CollectionAirtelRequest;
import pro.bakoai.apipvittransaction.entities.request.DisbursementAirtelRequest;
import pro.bakoai.apipvittransaction.entities.request.TransactionAirtelResponse;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.Sens;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
import pro.bakoai.apipvittransaction.http.entities.CollectionResponse;
import pro.bakoai.apipvittransaction.http.entities.DisbursementResponse;
import pro.bakoai.apipvittransaction.http.services.AirtelService;
import pro.bakoai.apipvittransaction.mappers.TransactionMapper;
import pro.bakoai.apipvittransaction.repositories.TransactionFinalRepository;
import pro.bakoai.apipvittransaction.repositories.TransactionHistoryRepository;
import pro.bakoai.apipvittransaction.repositories.TransactionRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@Transactional
@RequiredArgsConstructor
public class TransactionService {
    private final TransactionMapper transactionMapper;
    private final TransactionRepository transactionRepository;
    private final TransactionFinalRepository transactionFinalRepository;
    private final TransactionHistoryRepository transactionHistoryRepository;
    private final AccountOperationService accountOperationService;
    private final AirtelService airtelService;

    public TransactionRequest getOne(Long id) {
        log.info("### TransactionService.getOne({})", id);

        if  (id == null) {
            log.error("### ERROR. TransactionService.getOne: TransactionId is null");
            throw new NullEntityException(Long.class);
        }

        Optional<Transaction> transaction = getEntity(id);
        Optional<TransactionFinal> transactionFinal = transactionFinalRepository.findById(id);
        Optional<TransactionHistory> transactionHistory = transactionHistoryRepository.findById(id);

        if (transaction.isPresent() && (transactionFinal.isEmpty() && transactionHistory.isEmpty())) {
            return transactionMapper.toTransactionRequest(transaction.get());
        } else if (transactionFinal.isPresent() && transactionHistory.isEmpty()) {
            return transactionMapper.toTransactionRequest(transactionFinal.get());
        } else if (transactionHistory.isPresent()) {
            return transactionMapper.toTransactionRequest(transactionHistory.get());
        }


        throw new UnprocessableOperationException(ErrorEnum.AMBIGUOUS_TRANSACTION, "Transaction with id " + id + " is ambiguous");
    }


    public Optional<Transaction> getEntity(Long id) {
        log.info("### TransactionService.getEntity({})", id);

        return transactionRepository.findById(id);
    }

    public Boolean updateTransactionStatus(String referenceId, TransactionStatus status) {
        log.info("### TransactionService.updateTransactionStatus({})", referenceId);

        Optional<Transaction> optionalTransaction = transactionRepository.findByReferenceId(referenceId);

        if (optionalTransaction.isEmpty()) {
            log.error("### ERROR. TransactionService.updateTransactionStatus: Transaction with reference {} not found", referenceId);
            throw new EntityNotFoundException(Transaction.class);
        }

        Transaction transaction = optionalTransaction.get();
        Transaction updated = transactionMapper.updateTransactionStatus(transaction, status, "CALLBACK");
        transactionFinalRepository.save(transactionMapper.toTransactionFinal(updated));

        transactionRepository.delete(transaction);

        Boolean isDeleted = transactionRepository.findById(transaction.getId()).isEmpty();
        Boolean isSaved = transactionFinalRepository.findById(transaction.getId()).isPresent();

        if (status.equals(TransactionStatus.SUCCESS)) {
            Double balanceBefore = accountOperationService.getOneByAccountNumber(transaction.getOperationAccount()).getBalance();
            Double balanceAfter;

            if (transaction.getOperation().equals(TransactionOperation.PAIEMENT)) {
                AccountOperation operation = accountOperationService.updateBalance(transaction.getOperationAccount(), transaction.getAmount(), Sens.CREDIT);
                balanceAfter = operation.getBalance();
                return ((isDeleted && isSaved) && (balanceBefore + transaction.getAmount() == balanceAfter));
            } else if (transaction.getOperation().equals(TransactionOperation.MONNAIE)) {
                AccountOperation operation = accountOperationService.updateBalance(transaction.getOperationAccount(), transaction.getAmount(), Sens.DEBIT);
                balanceAfter = operation.getBalance();
                return ((isDeleted && isSaved) && (balanceBefore - transaction.getAmount() == balanceAfter));
            }
        }

        return (isDeleted && isSaved);
    }

    public TransactionInstantResponse makeTransaction(TransactionRequest request) {
        log.info("### TransactionService.makeAirtelTransaction({})", request);

        if (request == null) {
            log.error("### ERROR. TransactionService.makeAirtelTransaction: entity passed is null : {}", TransactionRequest.class.getSimpleName());
            throw new NullEntityException(TransactionRequest.class);
        }


        Transaction transaction = transactionMapper.createTransaction(request, request.getTransAccountOperation());
        checkTransactionReference(transaction);


        return switchOperationAndSave(transaction);
    }




//    @Scheduled(cron = "${transaction.migration.cron}")
    public void migrateTransactionsToHistory() {
        log.info("### TransactionService.migrateTransactionsToHistory()");

        LocalDateTime start = LocalDateTime.now().minusDays(30);
        List<TransactionFinal> transactions = transactionFinalRepository.findAllByCreatedAtBetween(start, LocalDateTime.now());

        transactions.forEach(transaction -> {
            transactionHistoryRepository.save(transactionMapper.toTransactionHistory(transaction));
            transactionFinalRepository.delete(transaction);
        });
    }

    private TransactionInstantResponse switchOperationAndSave(Transaction transaction) {

        if (transaction.getOperator().equals(Operator.AIRTEL_MONEY)) {

            // IF TRANSACTION IS OF PAIEMENT TYPE
            if (transaction.getOperation().equals(TransactionOperation.PAIEMENT)) {
                CollectionAirtelRequest request = transactionMapper.toCollectionAirtelRequest(transaction, transaction.getCountry());
                CollectionResponse response = airtelService.collection(request, transaction.getCountry(), transaction.getCurrency());

                if (response.getStatus().getIsSuccess()) {
                    transactionRepository.save(transaction);
                }

                return transactionMapper.toTransactionResponse(response, transaction.getOperationAccount(), response.getReferenceId(), transaction.getOperator(), TransactionOperation.PAIEMENT);
            }

            // IF TRANSACTION IS OF RENDU_MONNAIE TYPE
            if (transaction.getOperation().equals(TransactionOperation.MONNAIE)) {
                DisbursementAirtelRequest request = transactionMapper.toDisbursementAirtelRequest(transaction, transaction.getCountry());
                DisbursementResponse response = airtelService.disbursement(request, transaction.getCountry(), transaction.getCurrency());

                if (response.getStatus().getIsSuccess()) {
                    transactionRepository.save(transaction);
                }

                return transactionMapper.toTransactionResponse(response, transaction.getOperationAccount(), response.getReferenceId(), transaction.getOperator(), TransactionOperation.MONNAIE);
            }

        }

        return null;
    }

    private void checkTransactionReference(Transaction transaction) {
        Optional<Transaction> optionalTransaction = transactionRepository.findByReferenceId(transaction.getReferenceId());
        Optional<TransactionFinal> optionalTransactionFinal = transactionFinalRepository.findByReferenceId(transaction.getReferenceId());
        Optional<TransactionHistory> optionalTransactionHistory = transactionHistoryRepository.findByReferenceId(transaction.getReferenceId());

        LocalDateTime dateCompare = LocalDateTime.now().minusMonths(3);

        if (optionalTransaction.isPresent()) {

            if (optionalTransaction.get().getCreatedAt().isAfter(dateCompare)) {
                log.error("### ERROR. TransactionService.checkTransactionReference: Transaction with reference {} already exists", transaction.getReferenceId());
                throw new ExistingTransactionReferenceException(transaction.getReferenceId());
            }
        } else if (optionalTransactionFinal.isPresent()) {
            if (optionalTransactionFinal.get().getCreatedAt().isAfter(dateCompare)) {
                log.error("### ERROR. TransactionService.checkTransactionReference: Transaction with reference {} already exists", transaction.getReferenceId());
                throw new ExistingTransactionReferenceException(transaction.getReferenceId());
            }
        } else if (optionalTransactionHistory.isPresent()) {
            if (optionalTransactionHistory.get().getCreatedAt().isAfter(dateCompare)) {
                log.error("### ERROR. TransactionService.checkTransactionReference: Transaction with reference {} already exists", transaction.getReferenceId());
                throw new ExistingTransactionReferenceException(transaction.getReferenceId());
            }
        }

    }


}
