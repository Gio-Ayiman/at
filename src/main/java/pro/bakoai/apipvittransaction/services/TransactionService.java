package pro.bakoai.apipvittransaction.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.consts.Environment;
import pro.bakoai.apipvittransaction.consts.Message;
import pro.bakoai.apipvittransaction.core.exceptions.EntityNotFoundException;
import pro.bakoai.apipvittransaction.core.exceptions.ExistingTransactionReferenceException;
import pro.bakoai.apipvittransaction.core.exceptions.NullEntityException;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.core.utils.Const;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.*;
import pro.bakoai.apipvittransaction.entities.request.CollectionAirtelRequest;
import pro.bakoai.apipvittransaction.entities.request.DisbursementAirtelRequest;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.*;
import pro.bakoai.apipvittransaction.http.entities.CollectionResponse;
import pro.bakoai.apipvittransaction.http.entities.DisbursementResponse;
import pro.bakoai.apipvittransaction.http.entities.request.TransactionMoovRequest;
import pro.bakoai.apipvittransaction.http.entities.response.TransactionMoovResponse;
import pro.bakoai.apipvittransaction.http.services.AirtelService;
import pro.bakoai.apipvittransaction.http.services.MoovService;
import pro.bakoai.apipvittransaction.mappers.TransactionMapper;
import pro.bakoai.apipvittransaction.repositories.TransactionFinalRepository;
import pro.bakoai.apipvittransaction.repositories.TransactionHistoryRepository;
import pro.bakoai.apipvittransaction.repositories.TransactionRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static pro.bakoai.apipvittransaction.enums.Service.RESTFUL;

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
    private final MoovService moovService;
    private final KYCService kycService;
    private final TransactionTestService transactionTestService;
    private final CallbackService callbackService;
    private final Helper helper;

    public TransactionRequest getOne(Long id) {
        log.info("### TransactionService.getOne({})", id);

        if (id == null) {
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

    public Transaction getByOperatorTransactionId(String operatorTransactionId) {
        log.info("### TransactionService.getByOperatorTransactionId({})", operatorTransactionId);

        return transactionRepository.findByOperatorTransactionId(operatorTransactionId)
                .orElseThrow(() -> new EntityNotFoundException(Transaction.class));
    }

    @Deprecated
    public void updateTransactionStatus(String referenceId, TransactionStatus status, String updatedBy, String operatorReferenceId) {
        log.info("### TransactionService.updateTransactionStatus({})", referenceId);

        Optional<Transaction> optionalTransaction = transactionRepository.findByOperatorTransactionId(referenceId);
        Optional<TransactionFinal> optionalTransactionFinal = transactionFinalRepository.findByTransactionId(referenceId);
        Optional<TransactionTest> optionalTransactionTest = transactionTestService.findByOperationTransactionId(referenceId);

        if (optionalTransaction.isEmpty() && optionalTransactionTest.isEmpty() && optionalTransactionFinal.isEmpty()) {
            log.error("### ERROR. TransactionService.updateTransactionStatus: Transaction with reference {} not found", referenceId);
            return;
        }

        AbstractTransaction transaction = null;
        AccountOperation accountOperation = null;

        if (optionalTransaction.isPresent()) {
            log.info("### TransactionService.updateTransactionStatus: Transaction found in Transaction table");
            transaction = optionalTransaction.get();
            Transaction updated = (Transaction) transactionMapper.updateTransactionStatus(transaction, status, updatedBy);

            accountOperation = accountOperationService.getOneByCode(optionalTransaction.get().getOperationAccount());

            callbackService.sendCallBack(transaction, accountOperation.getMerchant().getId(), operatorReferenceId);

            transactionFinalRepository.save(transactionMapper.toTransactionFinal(updated));

            transactionRepository.delete(optionalTransaction.get());
        } else if (optionalTransactionFinal.isPresent()) {
            log.info("### TransactionService.updateTransactionStatus: Transaction found in TransactionFinal table");
            transaction = optionalTransactionFinal.get();
            TransactionFinal updated = (TransactionFinal) transactionMapper.updateTransactionStatus(optionalTransactionFinal.get(), status, updatedBy);

            accountOperation = accountOperationService.getOneByCode(optionalTransactionFinal.get().getOperationAccount());

            callbackService.sendCallBack(transaction, accountOperation.getMerchant().getId(), operatorReferenceId);
            transactionFinalRepository.save(updated);
        } else {
            log.info("### TransactionService.updateTransactionStatus: Transaction found in TransactionTest table");
            transaction = optionalTransactionTest.get();
            TransactionTest updated = (TransactionTest) transactionMapper.updateTransactionStatus(optionalTransactionTest.get(), status, updatedBy);

            accountOperation = accountOperationService.getOneByCode(optionalTransactionTest.get().getOperationAccount());

            transactionTestService.save(updated);
            callbackService.sendCallBack(transaction, accountOperation.getMerchant().getId(), operatorReferenceId);
        }


        Double totalAmount = transaction.getAmount();

        if (transaction.getOperation().equals(TransactionOperation.GIVE_CHANGE))
            if (transaction.getCharge().equals(TransactionCharge.MERCHANT))
                totalAmount = transaction.getAmount() - transaction.getFees();

        if (status.equals(TransactionStatus.SUCCESS)) {
            Sens sens = null;

            if (transaction.getOperation().equals(TransactionOperation.PAYMENT)) {
                sens = Sens.CREDIT;
            } else if (transaction.getOperation().equals(TransactionOperation.GIVE_CHANGE)) {
                sens = Sens.DEBIT;
            }

            accountOperationService.updateBalance(transaction.getOperationAccount(), totalAmount, sens);
        }
    }

    public Object createTransaction(TransactionRequest request) {
        log.info("### TransactionService.createTransaction({})", request);

        if (request == null) {
            log.error("### ERROR. TransactionService.createTransaction: entity passed is null : {}", TransactionRequest.class.getSimpleName());
            throw new NullEntityException(TransactionRequest.class);
        }

        AccountOperation accountOperation = accountOperationService.getOneByCode(request.getTransAccountOperation());

        if (request.getTransAmount() + accountOperation.getBalance() > accountOperation.getMaxBalance()) {
            log.error("### ERROR TransactionWebService.createWebTransaction() : Operation Account balance has been reached");
            throw new UnprocessableOperationException(ErrorEnum.OPERATION_ACCOUNT_BALANCE_REACHED);
        }

        Transaction transaction = transactionMapper.createTransaction(request, accountOperation.getCode(), accountOperation);

        return switchOperationAndSave(transaction, accountOperation);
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

    private Object switchOperationAndSave(Transaction transaction, AccountOperation accountOperation) {
        TransactionCharge ownerCharge = transaction.getCharge();
        TransactionCharge opCharge = transaction.getOpCharge();

        Double fees = BigDecimal.valueOf(helper.calculateFees(transaction, accountOperation))
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();

        Double opFees = BigDecimal.valueOf(helper.calculateOperatorFees(transaction))
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();

        Double amountReversed = 0.0;
        Double amountSentToOperator = transaction.getAmount();


        if (transaction.getOperation().equals(TransactionOperation.PAYMENT)) {

            // SI LE MARCHAND SUPPORTE TOUS LES FRAIS
            if (ownerCharge.equals(TransactionCharge.MERCHANT) && opCharge.equals(TransactionCharge.MERCHANT)) {
                amountReversed = transaction.getAmount() - (fees + opFees);
                switch (transaction.getOperator()) {
                    case AIRTEL_MONEY -> amountSentToOperator = transaction.getAmount() - opFees;
                    case MOOV_MONEY -> amountSentToOperator += 0;
                    // TODO a definir
                    case VISA_MASTERCARD -> amountSentToOperator += 0;
                }
            }


            // SI LE MARCHAND SUPPORTE UNIQUEMENT LES FRAIS PVIT
            if (ownerCharge.equals(TransactionCharge.MERCHANT) && !opCharge.equals(TransactionCharge.MERCHANT)) {
                amountReversed = transaction.getAmount() - fees;
                switch (transaction.getOperator()) {
                    case AIRTEL_MONEY -> amountSentToOperator += 0;
                    case MOOV_MONEY -> amountSentToOperator += 0;
                    // TODO a definir
                    case VISA_MASTERCARD -> amountSentToOperator += 0;
                }
            }

            // SI LE MARCHAND NE SUPPORTE AUCUN FRAIS
            if (!ownerCharge.equals(TransactionCharge.MERCHANT) && !opCharge.equals(TransactionCharge.MERCHANT)) {
                amountReversed = transaction.getAmount();
                switch (transaction.getOperator()) {
                    case AIRTEL_MONEY -> amountSentToOperator = transaction.getAmount() + fees;
                    case MOOV_MONEY -> amountSentToOperator += 0;
                    // TODO a definir
                    case VISA_MASTERCARD -> amountSentToOperator += 0;
                };
            }

            // SI LE MARCHAND SUPPORTE UNIQUEMENT LES FRAIS OPERATEURS
            if (!ownerCharge.equals(TransactionCharge.MERCHANT) && opCharge.equals(TransactionCharge.MERCHANT)) {
                switch (transaction.getOperator()) {
                    case AIRTEL_MONEY -> {
                        amountReversed = transaction.getAmount() - opFees;
                        amountSentToOperator = transaction.getAmount() + (fees - opFees);
                    }
                    case MOOV_MONEY -> {
                        amountReversed = transaction.getAmount();
                        amountSentToOperator += 0;
                    }
                    case VISA_MASTERCARD -> {
                        amountReversed = transaction.getAmount() - opFees;
                        //TODO a definir
                        amountSentToOperator += 0;
                    }
                }
            }

            // ===============

            // SI LE CUSTOMER SUPPORTE UNIQUEMENT LES FRAIS PVIT
            /*if (ownerCharge.equals(TransactionCharge.CUSTOMER) && !opCharge.equals(TransactionCharge.CUSTOMER)) {
                amountReversed = transaction.getAmount() - opFees;
                amountSentToOperator = transaction.getAmount() + (fees - opFees);
            }*/

            // SI LE CUSTOMER NE SUPPORTE AUCUN FRAIS
            /*if (!ownerCharge.equals(TransactionCharge.CUSTOMER) && !opCharge.equals(TransactionCharge.CUSTOMER)) {
                amountReversed = transaction.getAmount() - (fees + opFees);
                amountSentToOperator = transaction.getAmount() - opFees;
            }*/

            // SI LE CUSTOMER SUPPORTE UNIQUEMENT LES FRAIS OPERATEURS
            /*if (!ownerCharge.equals(TransactionCharge.CUSTOMER) && opCharge.equals(TransactionCharge.CUSTOMER)) {
                amountReversed = transaction.getAmount() - fees;
                amountSentToOperator = transaction.getAmount() + opFees;
            }*/

        }

        if (transaction.getOperation().equals(TransactionOperation.GIVE_CHANGE)) {
            // SI LE MARCHAND SUPPORTE TOUS LES FRAIS
            if (ownerCharge.equals(TransactionCharge.MERCHANT) && opCharge.equals(TransactionCharge.MERCHANT)) {
                amountReversed = transaction.getAmount() + fees;
                switch (transaction.getOperator()) {
                    case AIRTEL_MONEY -> amountSentToOperator += 0;
                    case MOOV_MONEY -> amountSentToOperator += 0;
                    case VISA_MASTERCARD -> amountSentToOperator += 0;
                }

            }

            // SI LE MARCHAND SUPPORTE UNIQUEMENT LES FRAIS PVIT
            if (ownerCharge.equals(TransactionCharge.MERCHANT) && !opCharge.equals(TransactionCharge.MERCHANT)) {
                amountReversed = transaction.getAmount() - fees;
                switch (transaction.getOperator()) {
                    case AIRTEL_MONEY -> amountSentToOperator += 0;
                    case MOOV_MONEY -> amountSentToOperator += 0;
                    case VISA_MASTERCARD -> amountSentToOperator += 0;
                }
            }

            // SI LE MARCHAND NE SUPPORTE AUCUN FRAIS
            if (!ownerCharge.equals(TransactionCharge.MERCHANT) && !opCharge.equals(TransactionCharge.MERCHANT)) {
                amountReversed = transaction.getAmount();
                switch (transaction.getOperator()) {
                    case AIRTEL_MONEY -> amountSentToOperator = transaction.getAmount() - fees;
                    case MOOV_MONEY -> amountSentToOperator += 0;
                    case VISA_MASTERCARD -> amountSentToOperator = transaction.getAmount() - fees;
                }
            }

            // SI LE MARCHAND SUPPORTE UNIQUEMENT LES FRAIS OPERATEURS
            if (!ownerCharge.equals(TransactionCharge.MERCHANT) && opCharge.equals(TransactionCharge.MERCHANT)) {
                switch (transaction.getOperator()) {
                    case AIRTEL_MONEY, VISA_MASTERCARD -> {
                        amountReversed = transaction.getAmount();
                        amountSentToOperator = transaction.getAmount() - fees;
                    }
                    case MOOV_MONEY ->  {
                        amountReversed = transaction.getAmount();
                        amountSentToOperator += 0;
                    }
                }
            }
        }

        String reference = helper.generateOperatorReferenceId(transaction);
        transaction.setOperatorTransactionId(reference);
        transaction.setFees(fees);
        transaction.setOpFees(opFees);
        transaction.setAccountOperation(accountOperation);
        transaction.setAmountReversed(amountReversed);
        transaction.setAmountSentToOperator(amountSentToOperator);

        if (transaction.getOperation().equals(TransactionOperation.GIVE_CHANGE)) {
            if ((transaction.getCharge().equals(TransactionCharge.CUSTOMER) && transaction.getOpCharge().equals(TransactionCharge.CUSTOMER)) && (transaction.getAmount() > accountOperation.getBalance())) {
                throw new UnprocessableOperationException(ErrorEnum.OPERATION_ACCOUNT_INSUFFICIENT_BALANCE);
            }

            if ((transaction.getCharge().equals(TransactionCharge.CUSTOMER) && transaction.getOpCharge().equals(TransactionCharge.MERCHANT)) && ((transaction.getAmount() + opFees) > accountOperation.getBalance())) {
                throw new UnprocessableOperationException(ErrorEnum.OPERATION_ACCOUNT_INSUFFICIENT_BALANCE);
            }

            if ((!transaction.getCharge().equals(TransactionCharge.CUSTOMER) && transaction.getOpCharge().equals(TransactionCharge.MERCHANT)) && ((transaction.getAmount() + fees + opFees) > accountOperation.getBalance())) {
                throw new UnprocessableOperationException(ErrorEnum.OPERATION_ACCOUNT_INSUFFICIENT_BALANCE);
            }

            if ((!transaction.getCharge().equals(TransactionCharge.CUSTOMER) && transaction.getOpCharge().equals(TransactionCharge.CUSTOMER)) && ((transaction.getAmount() + fees) > accountOperation.getBalance())) {
                throw new UnprocessableOperationException(ErrorEnum.OPERATION_ACCOUNT_INSUFFICIENT_BALANCE);
            }
        }

        if (transaction.getOperator().equals(Operator.AIRTEL_MONEY)) {
            return airtelTransaction(transaction, amountSentToOperator, accountOperation, fees);
        }


        if (transaction.getOperator().equals(Operator.MOOV_MONEY)) {
            TransactionCharge charge = null;

            if (ownerCharge.equals(TransactionCharge.MERCHANT) && opCharge.equals(TransactionCharge.MERCHANT)) {
                charge = TransactionCharge.MERCHANT;
            }

            if (ownerCharge.equals(TransactionCharge.MERCHANT) && !opCharge.equals(TransactionCharge.MERCHANT)) {
                charge = TransactionCharge.MERCHANT;
            }

            if (!ownerCharge.equals(TransactionCharge.MERCHANT) && !opCharge.equals(TransactionCharge.MERCHANT)) {
                charge = TransactionCharge.CUSTOMER;
            }

            if (!ownerCharge.equals(TransactionCharge.MERCHANT) && opCharge.equals(TransactionCharge.MERCHANT)) {
                charge = TransactionCharge.CUSTOMER;
            }


            return moovTransaction(transaction, amountSentToOperator, accountOperation, charge);
        }

        throw new UnprocessableOperationException(ErrorEnum.OPERATOR_FEATURE_NOT_IMPLEMENTED, String.format(ErrorEnum.UNPROCESSABLE_OPERATION.getMessage(), transaction.getOperation(), transaction.getOperator()));
    }

    public TransactionStatusResponse checkStatus(String referenceId, TransactionOperation operation) {
        log.info("### TransactionService.checkStatus({})", referenceId);

        Optional<TransactionFinal> transactionFinal = transactionFinalRepository.findByTransactionIdAndOperation(referenceId, operation);
        Optional<TransactionHistory> transactionHistory = transactionHistoryRepository.findByTransactionIdAndOperation(referenceId, operation);
        Optional<Transaction> transaction = transactionRepository.findByTransactionIdAndOperation(referenceId, operation);
        Optional<TransactionTest> transactionTest = transactionTestService.findByTransactionIdAndOperation(referenceId, operation);

        if (transaction.isPresent() && (transactionFinal.isEmpty() && transactionHistory.isEmpty())) {
            return transactionMapper.toTransactionStatusResponse(transaction.get());
        } else if (transactionFinal.isPresent() && transactionHistory.isEmpty()) {
            return transactionMapper.toTransactionStatusResponse(transactionFinal.get());
        } else if (transactionHistory.isPresent() && transactionFinal.isEmpty()) {
            return transactionMapper.toTransactionStatusResponse(transactionHistory.get());
        } else if (transactionTest.isPresent()) {
            return transactionMapper.toTransactionStatusResponse(transactionTest.get());
        }

        throw new UnprocessableOperationException(ErrorEnum.TRANSACTION_NOT_FOUND, referenceId);
    }


    public void checkTransactionReference(String transactionId, String accountOperationCode, TransactionOperation operation) {
        log.info("### TransactionService.checkTransactionReference({})", transactionId);
        LocalDateTime dateCompare = LocalDateTime.now().minusMonths(3);
        Long merchantId = accountOperationService.getOneByCode(accountOperationCode).getMerchant().getId();

        Optional<Transaction> optionalTransaction = transactionRepository.findByTransactionIdAndAccountOperation_Merchant_IdAndOperation(transactionId, merchantId, operation);

        if (optionalTransaction.isPresent()) {

            if (optionalTransaction.get().getCreatedAt().isAfter(dateCompare)) {
                log.error("### ERROR. TransactionService.checkTransactionReference: Transaction with reference {} already exists", transactionId);
                throw new ExistingTransactionReferenceException(transactionId);
            }
        }

        Optional<TransactionFinal> optionalTransactionFinal = transactionFinalRepository.findByTransactionIdAndAccountOperation_Merchant_IdAndOperation(transactionId, merchantId, operation);
        if (optionalTransactionFinal.isPresent()) {
            if (optionalTransactionFinal.get().getCreatedAt().isAfter(dateCompare)) {
                log.error("### ERROR. TransactionService.checkTransactionReference: Transaction with reference {} already exists", transactionId);
                throw new ExistingTransactionReferenceException(transactionId);
            }
        }

        Optional<TransactionHistory> optionalTransactionHistory = transactionHistoryRepository.findByTransactionIdAndAccountOperation_Merchant_IdAndOperation(transactionId, merchantId, operation);
        if (optionalTransactionHistory.isPresent()) {
            if (optionalTransactionHistory.get().getCreatedAt().isAfter(dateCompare)) {
                log.error("### ERROR. TransactionService.checkTransactionReference: Transaction with reference {} already exists", transactionId);
                throw new ExistingTransactionReferenceException(transactionId);
            }
        }

        Optional<TransactionTest> optionalTransactionTest = transactionTestService.findByTransactionIdAndAccountOperation_Merchant_Id(transactionId, merchantId, operation);
        if (optionalTransactionTest.isPresent()) {
            if (optionalTransactionTest.get().getCreatedAt().isAfter(dateCompare)) {
                log.error("### ERROR. TransactionService.checkTransactionReference: Transaction with reference {} already exists", transactionId);
                throw new ExistingTransactionReferenceException(transactionId);
            }
        }

    }

    private TransactionInstantResponse moovTransaction(Transaction transaction, Double amount, AccountOperation accountOperation, TransactionCharge chargeOwner) {
        TransactionMoovRequest transactionMoovRequest = transactionMapper.toMoovTransactionRequest(transaction, amount, chargeOwner);

        if (accountOperation.getEnvironment().equals(Environment.TEST)) {
//            transactionTestService.save(transaction);
            return makeTransactionTest(transaction, amount, accountOperation);
        } else {
            log.info("Transaction to save {}", transaction);
            transactionRepository.save(transaction);
        }

        String phoneNumber = Helper.normalizeGabonPhoneNumber(transaction.getMsisdn());
        log.info("Phone number normalized: {}", phoneNumber);

        transactionMoovRequest.setCustomerPhoneNumber(phoneNumber);
        transactionMoovRequest.setCurrency(Const.XAF_CURRENCY);

        TransactionMoovResponse response = moovService.createTransaction(transactionMoovRequest);
        String message = String.format(Message.PAYMENT_PENDING, transaction.getTransactionId());

        if (transaction.getOperation().equals(TransactionOperation.GIVE_CHANGE)) {
            updateTransactionV2(response.getOriginatorTransactionId(), TransactionStatus.valueOf(response.getStatus()), Const.SYSTEM, null);
            message = response.getStatus().equals(TransactionStatus.SUCCESS.name()) ?
                    String.format(Message.GIVE_CHANGE_PAYMENT_SUCCESSFUL, transaction.getTransactionId()) :
                    String.format(Message.GIVE_CHANGE_PAYMENT_FAILED, transaction.getTransactionId());
        }

        return transactionMapper.toTransactionResponse(response, transaction.getOperator(), transaction.getOperationAccount(), transaction.getTransactionId(), transaction.getOperatorTransactionId(), message, transaction.getOperation(), response.getCode() == 200 ? 200 : 400);
    }

    private Object airtelTransaction(Transaction transaction, Double finalAmount, AccountOperation accountOperation, Double fees) {

        // IF TRANSACTION IS OF PAYMENT TYPE
        if (transaction.getOperation().equals(TransactionOperation.PAYMENT)) {

            // IF TRANSACTION IS RESTFUL
            if (transaction.getService().equals(RESTFUL)) {
                CollectionAirtelRequest request = transactionMapper.toCollectionAirtelRequest(transaction, transaction.getCountry(), finalAmount);

                if (accountOperation.getEnvironment().equals(Environment.TEST)) {
                    return makeTransactionTest(transaction, finalAmount, accountOperation);
                } else {
                    transactionRepository.save(transaction);
                }

                CollectionResponse response = airtelService.collection(request, transaction.getCountry(), transaction.getCurrency());
                return transactionMapper.toTransactionResponse(response, transaction.getOperationAccount(), transaction.getTransactionId(), transaction.getOperatorTransactionId(), transaction.getOperator(), TransactionOperation.PAYMENT, 200);

            }

        }

        // IF TRANSACTION IS OF GIVE_CHANGE TYPE
        if (transaction.getOperation().equals(TransactionOperation.GIVE_CHANGE)) {
            if (canProceedTransactionForCustomer(Operator.AIRTEL_MONEY, transaction.getCountry(), transaction.getCurrency(), transaction.getMsisdn())) {

                DisbursementAirtelRequest request = transactionMapper.toDisbursementAirtelRequest(transaction, transaction.getCountry(), finalAmount);

                if (accountOperation.getEnvironment().equals(Environment.TEST)) {
//                    transactionTestService.save(transaction);
                    return makeTransactionTest(transaction, finalAmount, accountOperation);
                } else {
                    transactionRepository.save(transaction);
                }

                DisbursementResponse response = airtelService.disbursement(request, transaction.getCountry(), transaction.getCurrency());

                TransactionStatus status = response.getStatus().getIsSuccess() ? TransactionStatus.SUCCESS : TransactionStatus.FAILED;

                updateTransactionV2(response.getReferenceId(), status, Const.SYSTEM, null);

                return transactionMapper.toTransactionResponse(response, transaction.getOperationAccount(), transaction.getTransactionId(), transaction.getOperatorTransactionId(), transaction.getOperator(), TransactionOperation.GIVE_CHANGE, response.getStatus().getIsSuccess() ? 200 : 400);
            }
        }

        throw new UnprocessableOperationException(ErrorEnum.OPERATOR_FEATURE_NOT_IMPLEMENTED, String.format(ErrorEnum.UNPROCESSABLE_OPERATION.getMessage(), transaction.getOperation(), transaction.getOperator()));
    }

    private boolean canProceedTransactionForCustomer(Operator operator, String country, String currency, String customerPhone) {
        if (operator.equals(Operator.AIRTEL_MONEY)) {
            return checkAirtelKyc(customerPhone, country, currency);
        }

        if (operator.equals(Operator.MOOV_MONEY)) {
            String requestReference = Helper.generateUniqueRequestReference(helper.getNextValTransactionSeq());
            return checkMoovKyc(customerPhone, requestReference);
        }

        return false;
    }

    private boolean checkAirtelKyc(String customerPhone, String country, String currency) {
        KYCResponse kycResponse = kycService.getAirtelKyc(customerPhone, country, currency);

        if (kycResponse.getIsPinSet().equals(Boolean.FALSE)) {
            throw new UnprocessableOperationException(ErrorEnum.CUSTOMER_PIN_NOT_SET);
        }
        checkCustomerPhoneStatus(kycResponse);

        return !kycResponse.getIsBlocked() && kycResponse.getPhoneNumber().equals(customerPhone);
    }

    private boolean checkMoovKyc(String customerPhoneNumber, String requestReference) {
        KYCResponse response = kycService.getMoovKyc(customerPhoneNumber, requestReference);
        checkCustomerPhoneStatus(response);

        return !response.getIsBlocked() && response.getPhoneNumber().equals(customerPhoneNumber);
    }


    private void checkCustomerPhoneStatus(KYCResponse kyc) {
        if (kyc.getIsBlocked().equals(Boolean.TRUE)) {
            throw new UnprocessableOperationException(ErrorEnum.CUSTOMER_BLOCKED);
        }
    }

    private void updateAccountBalance(AbstractTransaction transaction, TransactionStatus status) {

        TransactionWebService.updateAccountBalance(transaction, status, accountOperationService);
    }

    private TransactionInstantResponse makeTransactionTest(AbstractTransaction transaction, Double finalAmount, AccountOperation accountOperation) {
        TransactionTest transactionTest = transactionTestService.toTransactionTest(transaction, accountOperation);


        TransactionTest saved = transactionTestService.makeTransactionTest(transactionTest, finalAmount, null);
        CallbackResponse callbackBackResponse = callbackService.sendTestCallback(transactionTest, accountOperation.getMerchant().getId());

        saved.setMerchantResponseCode(callbackBackResponse == null ? 0 : callbackBackResponse.getResponseCode());

        String sms = null;
        String nickname = accountOperation.getMerchant().getNickname();

        if (saved.getStatus().equals(TransactionStatus.SUCCESS)) {
            if (saved.getOperation().equals(TransactionOperation.PAYMENT)) {
                sms = String.format(Message.SMS_PAYMENT, saved.getAmount(), saved.getTransactionId(), nickname, saved.getFees(), 0);
            } else if (saved.getOperation().equals(TransactionOperation.GIVE_CHANGE)) {
                sms = String.format(Message.SMS_GIVE_CHANGE, saved.getAmount(), saved.getMsisdn(), accountOperation.getBalance());
            }
        } else {
            sms = "Transaction échouée";
        }

        saved.setSms(sms);
        transactionTestService.update(saved);

        updateAccountBalance(transactionTest, transactionTest.getStatus());

        return transactionTestService.toResponse(saved);
    }

    public void updateMerchantCallbackResponse(CallbackResponse callbackResponse) {
        log.info("### TransactionService.updateMerchantCallbackResponse({})", callbackResponse);

        Optional<TransactionTest> transactionTest = transactionTestService.findByTransactionId(callbackResponse.getTransactionId());

        transactionTest.ifPresent(test -> transactionTestService.updateMerchantCallbackResponseCode(test, callbackResponse.getResponseCode()));
        if (transactionTest.isEmpty())
            log.info("### TransactionService.updateMerchantCallbackResponse: TransactionTest not found");
    }

    public boolean proceedIfCallbackHasAlreadySent(AbstractTransaction transaction, TransactionStatus status) {
        if (transaction.getStatus().equals(TransactionStatus.FAILED) && status.equals(TransactionStatus.SUCCESS) && transaction.getOperator().equals(Operator.MOOV_MONEY)) {
            transaction.setStatus(status);
            AbstractTransaction transToSendCallback = null;

            if (transaction instanceof TransactionFinal trans)
                transToSendCallback = transactionFinalRepository.save(trans);

            if (transaction instanceof Transaction trans)
                transToSendCallback = transactionRepository.save(trans);

            if (transToSendCallback != null)
                callbackService.sendCallBack(transToSendCallback, transToSendCallback.getAccountOperation().getMerchant().getId(), transToSendCallback.getOperatorTransactionId());

            return true;
        }

        if (transaction.getStatus().equals(TransactionStatus.SUCCESS) && status.equals(TransactionStatus.FAILED) && transaction.getOperator().equals(Operator.MOOV_MONEY)) {
            // TODO : Implement send alert by email or WhatsApp
            return true;
        }

        return false;
    }

    public void updateTransactionV2(String referenceId, TransactionStatus status, String updatedBy, String operatorReferenceId) {
        AbstractTransaction transaction = null;
        AccountOperation accountOperation;


        Optional<Transaction> optionalTransaction = transactionRepository.findByOperatorTransactionId(referenceId);
        if (optionalTransaction.isPresent()) {
            log.info("### TransactionService.updateTransactionV2: Transaction found in Transaction table");
            transaction = optionalTransaction.get();

            if (proceedIfCallbackHasAlreadySent(transaction, status)) return;

            Transaction updated = (Transaction) transactionMapper.updateTransactionStatus(transaction, status, updatedBy);

            accountOperation = accountOperationService.getOneByCode(optionalTransaction.get().getOperationAccount());

            callbackService.sendCallBack(transaction, accountOperation.getMerchant().getId(), operatorReferenceId);

            transactionFinalRepository.save(transactionMapper.toTransactionFinal(updated));

            transactionRepository.delete(optionalTransaction.get());
            updateBalanceFromTransaction(transaction, status);
            return;
        }

        Optional<TransactionFinal> optionalTransactionFinal = transactionFinalRepository.findByTransactionId(referenceId);
        if (optionalTransactionFinal.isPresent()) {
            log.info("### TransactionService.updateTransactionV2: Transaction found in TransactionFinal table");
            transaction = optionalTransactionFinal.get();
            TransactionFinal updated = (TransactionFinal) transactionMapper.updateTransactionStatus(optionalTransactionFinal.get(), status, updatedBy);

            accountOperation = accountOperationService.getOneByCode(optionalTransactionFinal.get().getOperationAccount());

            callbackService.sendCallBack(transaction, accountOperation.getMerchant().getId(), operatorReferenceId);
            transactionFinalRepository.save(updated);
            updateBalanceFromTransaction(transaction, status);
            proceedIfCallbackHasAlreadySent(transaction, status);
            return;
        }


        Optional<TransactionTest> optionalTransactionTest = transactionTestService.findByOperationTransactionId(referenceId);
        if (optionalTransactionTest.isPresent()) {
            log.info("### TransactionService.updateTransactionV2: Transaction found in TransactionTest table");
            transaction = optionalTransactionTest.get();

            if (proceedIfCallbackHasAlreadySent(transaction, status)) return;

            TransactionTest updated = (TransactionTest) transactionMapper.updateTransactionStatus(optionalTransactionTest.get(), status, updatedBy);

            accountOperation = accountOperationService.getOneByCode(optionalTransactionTest.get().getOperationAccount());

            transactionTestService.save(updated);
            updateBalanceFromTransaction(transaction, status);
            callbackService.sendCallBack(transaction, accountOperation.getMerchant().getId(), operatorReferenceId);
        }

        log.error("### TransactionService.updateTransactionV2() ### ERROR : Transaction {} not found ####", referenceId);
    }

    private void updateBalanceFromTransaction(AbstractTransaction transaction, TransactionStatus status) {
        Double totalAmount = transaction.getAmount();


        /*if (transaction.getOperation().equals(TransactionOperation.PAYMENT)) {
            if (ownerCharge.equals(TransactionCharge.MERCHANT)) {

            }
        }*/

        if (transaction.getOperation().equals(TransactionOperation.GIVE_CHANGE))
            if (transaction.getCharge().equals(TransactionCharge.MERCHANT))
                totalAmount = transaction.getAmount() - transaction.getFees();

        if (status.equals(TransactionStatus.SUCCESS)) {
            Sens sens = null;

            if (transaction.getOperation().equals(TransactionOperation.PAYMENT)) {
                sens = Sens.CREDIT;
            } else if (transaction.getOperation().equals(TransactionOperation.GIVE_CHANGE)) {
                sens = Sens.DEBIT;
            }

            accountOperationService.updateBalance(transaction.getOperationAccount(), totalAmount, sens);
        }
    }

}
