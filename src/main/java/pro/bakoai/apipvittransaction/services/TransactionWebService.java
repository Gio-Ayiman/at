package pro.bakoai.apipvittransaction.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.consts.Environment;
import pro.bakoai.apipvittransaction.consts.Message;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.core.utils.Const;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.*;
import pro.bakoai.apipvittransaction.entities.request.CollectionAirtelRequest;
import pro.bakoai.apipvittransaction.entities.request.UpdateVisaStatusRequest;
import pro.bakoai.apipvittransaction.entities.request.UpdateVisaStatusResponse;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.*;
import pro.bakoai.apipvittransaction.http.entities.CollectionResponse;
import pro.bakoai.apipvittransaction.http.entities.request.TransactionMoovRequest;
import pro.bakoai.apipvittransaction.http.entities.response.TransactionMoovResponse;
import pro.bakoai.apipvittransaction.http.services.AirtelService;
import pro.bakoai.apipvittransaction.http.services.MoovService;
import pro.bakoai.apipvittransaction.http.services.VisaService;
import pro.bakoai.apipvittransaction.mappers.TransactionMapper;
import pro.bakoai.apipvittransaction.mappers.TransactionUrlMapper;
import pro.bakoai.apipvittransaction.repositories.TransactionFinalRepository;
import pro.bakoai.apipvittransaction.repositories.TransactionRepository;
import pro.bakoai.apipvittransaction.repositories.TransactionUrlRepo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Slf4j
@Transactional
@RequiredArgsConstructor
public class TransactionWebService {
    private final TransactionUrlRepo transactionUrlRepo;
    private final TransactionUrlMapper transactionUrlMapper;
    private final AccountOperationService accountOperationService;
    private final TransactionMapper transactionMapper;
    private final TransactionRepository transactionRepository;
    private final TransactionTestService transactionTestService;
    private final TransactionFinalRepository transactionFinalRepository;
    private final Helper helper;
    private final MoovService moovService;
    private final AirtelService airtelService;
    private final CallbackService callbackService;
    private final UrlService urlService;
    private final VisaService visaService;


    @Value("${application.transaction-url.base-path}")
    private String transactionUrlBasePath;

    @Value("${application.transaction-url.payment-path}")
    private String transactionUrlPaymentPath;

    @Value("${application.transaction-url.expiration-time}")
    private int transactionUrlExpirationTime;


    public TransactionUrl getEntityByUrlKey(String urlKey) {
        log.info("### TransactionWebService.findByUrlKey({})", urlKey);

        return transactionUrlRepo.findByUrlKey(urlKey)
                .orElseThrow(() -> new UnprocessableOperationException(ErrorEnum.TRANSACTION_NOT_FOUND));
    }

    public TransactionUrlResponse findByUrlKey(String urlKey) {
        log.info("### TransactionWebService.findByUrlKey({})", urlKey);

        Optional<TransactionUrl> transactionUrl = transactionUrlRepo.findByUrlKey(urlKey);

        if (transactionUrl.isPresent()) {
            return transactionUrlMapper.toTransactionUrlResponse(transactionUrl.get(), transactionUrl.get().isUsed(), transactionUrl.get().isOpened());
        }

        Optional<Transaction> transaction = transactionRepository.findByUrlKey(urlKey);
        if (transaction.isPresent()) {
            return transactionUrlMapper.toTransactionUrlResponse(transaction.get(), transaction.get().isUsed(), transaction.get().isOpened());
        }

        Optional<TransactionTest> transactionTest = transactionTestService.findByUrlKey(urlKey);
        if (transactionTest.isPresent()) {
            return transactionUrlMapper.toTransactionUrlResponse(transactionTest.get(), transactionTest.get().isUsed(), transactionTest.get().isOpened());
        }

        throw new UnprocessableOperationException(ErrorEnum.TRANSACTION_NOT_FOUND);

    }

    public Optional<TransactionUrl> findByReference(String reference) {
        log.info("### TransactionWebService.findByReference({})", reference);

        Optional<TransactionUrl> transactionUrl = transactionUrlRepo.findByTransactionId(reference);
        if (transactionUrl.isPresent()) return transactionUrl;

        return transactionUrlRepo.findByOperatorTransactionId(reference);
    }


    public WebUrlResponse createWebTransaction(TransactionRequest request) {
        log.info("### TransactionWebService.createWebTransaction({})", request);

        AccountOperation account = accountOperationService.getOneByCode(request.getTransAccountOperation());

        if (request.getTransAmount() + account.getBalance() > account.getMaxBalance()) {
            log.error("### ERROR TransactionWebService.createWebTransaction() : Operation Account balance has been reached");
            throw new UnprocessableOperationException(ErrorEnum.OPERATION_ACCOUNT_BALANCE_REACHED);
        }

        Transaction transaction = transactionMapper.createTransaction(request, account.getCode(), account);

        Long nextSeqValue = transactionUrlRepo.findNextTransactionUrlRefSeq();
        String urlKey = Helper.generateUniqueTransUrlRef(account.getCode(), nextSeqValue);
        String encodedUrlKey = Helper.encodeBase64UrlSafe(urlKey);
        LocalDateTime expirationDate = LocalDateTime.now().plusMinutes(transactionUrlExpirationTime);
        String operatorReferenceId = Helper.generateOperatorReferenceId(transaction, nextSeqValue);

        String failedRedirectionUrl = urlService.getUrlValue(transaction.getFailedRedirectionUrlCode());
        String redirectionUrl = urlService.getUrlValue(transaction.getRedirectionUrlCode());
        transaction.setOperatorTransactionId(operatorReferenceId);

        TransactionUrl transactionUrl = transactionUrlMapper.toTransactionUrl(transaction, failedRedirectionUrl, redirectionUrl, account);
        transactionUrl.setUrlKey(encodedUrlKey);
        transactionUrl.setExpiresAt(expirationDate);
        transactionUrl.setUsed(Boolean.FALSE);
        transactionUrl.setOpened(Boolean.FALSE);

        transactionUrlRepo.save(transactionUrl);

        return WebUrlResponse.builder()
                .url(transactionUrlBasePath + encodedUrlKey + transactionUrlPaymentPath)
                .merchantReferenceId(transactionUrl.getTransactionId())
                .status(TransactionStatus.SUCCESS)
                .statusCode(200)
                .build();
    }

    public Transaction toTransaction(TransactionUrl transactionUrl) {
        return transactionUrlMapper.toTransaction(transactionUrl);
    }


    public Object validateWebTransaction(String urlKey, String customerAccountNumber, String operatorCode) {
        log.info("### TransactionWebService.validateTransactionLink({})", urlKey);

        Optional<Transaction> transactionUrl = transactionRepository.findByUrlKey(urlKey);

        Operator operator = Helper.getGabonRightOperator(customerAccountNumber);

        if (operatorCode != null) operator = Operator.valueOf(operatorCode);

        if (transactionUrl.isEmpty()) {
            throw new UnprocessableOperationException(ErrorEnum.TRANSACTION_NOT_FOUND, transactionUrl.get().getTransactionId());
        }

        if (transactionUrl.get().getExpiresAt().isBefore(LocalDateTime.now()))
            throw new UnprocessableOperationException(ErrorEnum.TRANSACTION_EXPIRED);
        if (transactionUrl.get().isUsed())
            throw new UnprocessableOperationException(ErrorEnum.TRANSACTION_LINK_USED);
        transactionUrl.get().setUsed(Boolean.TRUE);

        return validateTransactionUrl(transactionUrl.get(), customerAccountNumber, operator);
    }

    public void usedLink(String urlKey, boolean isOpened) {
        log.info("### TransactionWebService.usedLink({})", urlKey);

        Optional<Transaction> transaction = transactionRepository.findByUrlKey(urlKey);
        Optional<TransactionTest> transactionTest = transactionTestService.findByUrlKey(urlKey);

        if (transaction.isEmpty() && transactionTest.isEmpty()) {
            throw new UnprocessableOperationException(ErrorEnum.TRANSACTION_NOT_FOUND);
        }

        if (isOpened) {
            if (transaction.isPresent()) {
                Transaction trans = transaction.get();
                trans.setOpened(Boolean.TRUE);
                transactionRepository.save(trans);
            } else {
                TransactionTest trans = transactionTest.get();
                trans.setOpened(Boolean.TRUE);
                transactionTestService.save(trans);
            }
        }

        if (!isOpened) {
            if (transaction.isPresent()) {
                Transaction trans = transaction.get();
                trans.setUsed(Boolean.TRUE);
                transactionRepository.save(trans);
            } else {
                TransactionTest trans = transactionTest.get();
                trans.setUsed(Boolean.TRUE);
                transactionTestService.save(trans);
            }
        }

    }

    public Object validateTransactionUrl(AbstractTransaction transaction, String customerAccountNumber, Operator operator) {
        log.info("### TransactionWebService.validateTransactionUrl({})", transaction);

        AccountOperation accountOperation = accountOperationService.getOneByCode(transaction.getOperationAccount());
        String reference = helper.generateOperatorReferenceId(transaction);

        log.info("## OPERATOR : {}", operator);

//        Double fees = operator != null ? helper.calculateFees(transaction, accountOperation, operator) : helper.calculateFees(transaction, accountOperation);
//        Double finalAmount = helper.calculateFinalAmount(transaction, fees);

//        transaction.setFees(fees);
        if (operator != null) transaction.setOperator(operator);
        log.info("## Transaction operator {} ", transaction.getOperator());

        if (customerAccountNumber != null) transaction.setMsisdn(customerAccountNumber);
        transaction.setOperatorTransactionId(reference);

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
                }
                ;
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


        }

        /*if (transaction.getOperation().equals(TransactionOperation.GIVE_CHANGE)) {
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
                    case MOOV_MONEY -> {
                        amountReversed = transaction.getAmount();
                        amountSentToOperator += 0;
                    }
                }
            }
        }
*/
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

        if (accountOperation.getEnvironment().equals(Environment.TEST)) {

            TransactionTest transactionTest = transactionTestService.toTransactionTest(transaction, accountOperation);

            TransactionTest saved = transactionTestService.makeTransactionTest(transactionTest, amountReversed, null);

            if (transaction instanceof TransactionUrl transactionUrl) {
                transactionUrlRepo.delete(transactionUrl);
            }

            CallbackResponse callbackResponse = callbackService.sendTestCallback(transactionTest, accountOperation.getMerchant().getId());
            saved.setMerchantResponseCode(callbackResponse == null ? 0 : callbackResponse.getResponseCode());
            transactionTestService.update(saved);

            updateAccountBalance(transactionTest, transactionTest.getStatus());

            return transactionTestService.toResponse(saved);
        } else {
            log.info("## TRANSACTION OPERATOR {}", transaction.getOperator());
            if (transaction instanceof TransactionUrl transactionUrl) {
                TransactionUrl transUrl = transactionUrlRepo.save(transactionUrl);
                Transaction trans = transactionMapper.toTransaction(transUrl);

                log.info("## OPERAA {}", operator);
                if (operator == null) operator = transactionUrl.getOperator();
                

                if (operator.equals(Operator.AIRTEL_MONEY)) {
                    log.info("AIRTEL OPER");
                    return validateAirtelTransactionUrl(transactionUrl, amountReversed);
                }

                if (operator.equals(Operator.MOOV_MONEY)) {
                    log.info("MOOV OPER");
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

                    transactionRepository.save(trans);
                    return validateMoovTransactionUrl(transactionUrl, amountReversed, charge);
                }
            }

        }


        throw new UnprocessableOperationException(ErrorEnum.OPERATOR_FEATURE_NOT_IMPLEMENTED);

    }

    private Object validateMoovTransactionUrl(TransactionUrl transactionUrl, Double finalAmount, TransactionCharge charge) {
        log.info("### TransactionWebService.validateMoovTransactionUrl({})", transactionUrl);

        TransactionMoovRequest transactionMoovRequest = transactionMapper.toMoovTransactionRequest(transactionUrl, finalAmount, charge);

        String phoneNumber = Helper.normalizeGabonPhoneNumber(transactionUrl.getMsisdn());
        log.info("Phone number normalized: {}", phoneNumber);

        transactionMoovRequest.setCustomerPhoneNumber(phoneNumber);
        transactionMoovRequest.setCurrency(Const.XAF_CURRENCY);

        TransactionMoovResponse response = moovService.createTransaction(transactionMoovRequest);
        String message = String.format(Message.PAYMENT_PENDING, transactionUrl.getTransactionId());

        return transactionMapper.toTransactionResponse(response, transactionUrl.getOperator(), transactionUrl.getOperationAccount(), transactionUrl.getTransactionId(), transactionUrl.getOperatorTransactionId(), message, transactionUrl.getOperation(), response.getCode() == 200 ? 200 : 400);
    }

    public FeesResponse getFees(String urlKey, String operatorCode) {
        log.info("### TransactionWebService.getFees({}, {})", urlKey, operatorCode);


        AccountOperation accountOperation = null;

        Optional<TransactionUrl> transactionUrl = transactionUrlRepo.findByUrlKey(urlKey);
        Operator operator = Operator.valueOf(operatorCode);

        if (transactionUrl.isPresent()) {
            accountOperation = accountOperationService.getOneByCode(transactionUrl.get().getOperationAccount());
            Double fees = helper.calculateFees(transactionUrl.get(), accountOperation, operator);
            return transactionUrlMapper.toFeesResponse(transactionUrl.get().getAmount(), fees);
        }

        Optional<Transaction> transaction = transactionRepository.findByUrlKey(urlKey);
        if (transaction.isPresent()) {
            accountOperation = accountOperationService.getOneByCode(transaction.get().getOperationAccount());
            Double fees = helper.calculateFees(transaction.get(), accountOperation, operator);
            return transactionUrlMapper.toFeesResponse(transaction.get().getAmount(), fees);
        }

        Optional<TransactionTest> transactionTest = transactionTestService.findByUrlKey(urlKey);

        if (transactionTest.isPresent()) {
            accountOperation = accountOperationService.getOneByCode(transactionTest.get().getOperationAccount());
            Double fees = helper.calculateFees(transactionTest.get(), accountOperation, operator);
            return transactionUrlMapper.toFeesResponse(transactionTest.get().getAmount(), fees);
        }

        throw new UnprocessableOperationException(ErrorEnum.TRANSACTION_NOT_FOUND);
    }


    private Object validateAirtelTransactionUrl(TransactionUrl transactionUrl, Double amount) {
        log.info("### TransactionWebService.validateAirtelTransactionUrl({})", transactionUrl);


        CollectionAirtelRequest request = transactionUrlMapper.toCollectionAirtelRequest(transactionUrl, amount);


        CollectionResponse response = airtelService.collection(request, transactionUrl.getCountry(), transactionUrl.getCurrency());

        return transactionMapper.toTransactionResponse(response, transactionUrl.getOperationAccount(), response.getReferenceId(), transactionUrl.getOperatorTransactionId(), transactionUrl.getOperator(), TransactionOperation.PAYMENT, response.getStatus().getIsSuccess() ? 200 : 400);
    }

    public void deleteTransactionUrl(TransactionUrl transactionUrl) {
        log.info("### TransactionWebService.deleteTransactionUrl({})", transactionUrl);

        transactionUrlRepo.delete(transactionUrl);
    }

    public void updateAccountBalance(AbstractTransaction transaction, TransactionStatus status) {

        updateAccountBalance(transaction, status, accountOperationService);

    }

    public static void updateAccountBalance(AbstractTransaction transaction, TransactionStatus status, AccountOperationService accountOperationService) {
        if (status.equals(TransactionStatus.SUCCESS)) {
            Sens sens = null;

            if (transaction.getOperation().equals(TransactionOperation.PAYMENT)) {
                sens = Sens.CREDIT;
            } else if (transaction.getOperation().equals(TransactionOperation.GIVE_CHANGE)) {
                sens = Sens.DEBIT;
            }

            accountOperationService.updateBalance(transaction.getOperationAccount(), transaction.getAmount(), sens);
        }
    }

    public UpdateVisaStatusResponse updateStatusVisaTransaction(UpdateVisaStatusRequest request) {
        log.info("### TransactionWebService.updateStatusVisaTransaction({})", request);

        StatusResponse response = visaService.getVisaStatus(request.getReferenceOperator());

        Optional<TransactionUrl> transactionUrl = findByReference(request.getReference());


        AbstractTransaction transaction;

        if (transactionUrl.isPresent()) {
            transaction = transactionUrl.get();
        } else {
            Optional<Transaction> transactionEvent = transactionRepository.findByTransactionId(request.getReference());
            if (transactionEvent.isPresent()) {
                transaction = transactionEvent.get();
            } else {
                Optional<TransactionTest> transactionTest = transactionTestService.findByReference(request.getReference());

                if (transactionTest.isPresent()) {
                    transaction = transactionTest.get();
                } else {
                    throw new UnprocessableOperationException(ErrorEnum.TRANSACTION_NOT_FOUND);
                }
            }
        }

        switch (response.getStatus()) {
            case "SUCCESSFUL":
                saveFinalTransaction(transaction, TransactionStatus.SUCCESS, request.getReferenceOperator());
                break;
            case "FAILED", "CANCELED":
                saveFinalTransaction(transaction, TransactionStatus.FAILED, transaction.getVisaReference());
                break;
            default:
                saveFinalTransaction(transaction, TransactionStatus.AMBIGUOUS, request.getReferenceOperator());
        }

        String url = transaction.getStatus().equals(TransactionStatus.SUCCESS) ? transaction.getRedirectionUrl() : transaction.getFailedRedirectionUrl();

        return UpdateVisaStatusResponse.builder()
                .url(url)
                .build();
    }

    private void saveFinalTransaction(AbstractTransaction transaction, TransactionStatus status, String visaRef) {
        transaction.setStatus(status);
        transaction.setVisaReference(visaRef);
        TransactionFinal transactionFinal = transactionMapper.toTransactionFinal(Optional.of(transaction));
        transactionFinalRepository.save(transactionFinal);

        if (status.equals(TransactionStatus.SUCCESS)) {
            updateAccountBalance(transaction, TransactionStatus.SUCCESS);
        }
    }

    public void initiateTransaction(String urlKey) {
        log.info("#### TransactionWebService.initiateTransaction({})", urlKey);

        Optional<TransactionUrl> transactionUrl = transactionUrlRepo.findByUrlKey(urlKey);

        if (transactionUrl.isPresent()) {
            Transaction transaction = transactionUrlMapper.toTransaction(transactionUrl.get());
            transactionRepository.save(transaction);
            transactionUrlRepo.delete(transactionUrl.get());
        }
    }
}
