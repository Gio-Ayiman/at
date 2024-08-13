package pro.bakoai.apipvittransaction.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.core.utils.Const;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.*;
import pro.bakoai.apipvittransaction.entities.request.DisbursementAirtelRequest;
import pro.bakoai.apipvittransaction.entities.request.ValidateRepatriationRequest;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.RepatriationMode;
import pro.bakoai.apipvittransaction.enums.TransactionCharge;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.http.entities.DisbursementResponse;
import pro.bakoai.apipvittransaction.http.entities.request.TransactionMoovRequest;
import pro.bakoai.apipvittransaction.http.entities.response.TransactionMoovResponse;
import pro.bakoai.apipvittransaction.http.services.AirtelService;
import pro.bakoai.apipvittransaction.http.services.MoovService;
import pro.bakoai.apipvittransaction.mappers.RepatriationMapper;
import pro.bakoai.apipvittransaction.repositories.AccountOperationRepository;
import pro.bakoai.apipvittransaction.repositories.RepatriationAccountRepository;
import pro.bakoai.apipvittransaction.repositories.RepatriationRequestRepository;
import pro.bakoai.apipvittransaction.repositories.RepatriationTransactionRepository;

@Slf4j
@Service
@RequiredArgsConstructor
public class RepatriationService {
    private final RepatriationAccountRepository repatriationAccountRepository;
    private final RepatriationRequestRepository repatriationRequestRepository;
    private final AccountOperationRepository accountOperationRepository;
    private final RepatriationTransactionRepository repatriationTransactionRepository;
    private final AirtelService airtelService;
    private final MoovService moovService;
    private final RepatriationMapper repatriationMapper;


    public void validateRepatriationRequest(ValidateRepatriationRequest validateRepatriationRequest) {
        log.info("### RepatriationService.validateRepatriationRequest({}) ###", validateRepatriationRequest);

        RepatriationRequest repatriationRequest = repatriationRequestRepository.findByReference(validateRepatriationRequest.getReference())
                .orElseThrow(() -> new UnprocessableOperationException(ErrorEnum.ENTITY_NOT_FOUND));

        AccountOperation accountOperation = accountOperationRepository.findById(repatriationRequest.getOperationAccountId())
                .orElseThrow(() -> new UnprocessableOperationException(ErrorEnum.ENTITY_NOT_FOUND));

        RepatriationAccount repatriationAccount = repatriationAccountRepository.findById(repatriationRequest.getRepatriationAccountId())
                .orElseThrow(() -> new UnprocessableOperationException(ErrorEnum.ENTITY_NOT_FOUND));


        proceedRepatriation(
                accountOperation,
                repatriationAccount,
                repatriationRequest.getAmount(),
                repatriationRequest.getFees(),
                repatriationRequest.getId(),
                repatriationRequest.getReference(),
                RepatriationMode.MANUAL,
                validateRepatriationRequest.getTransType()
        );
    }

    public void autoRepatriation(String accountOperationCode, Double transactionAmount, String transactionReference) {
        log.info("### RepatriationService.autoRepatriation({}, {}, {}) ###", accountOperationCode, transactionAmount, transactionReference);

        AccountOperation accountOperation = accountOperationRepository.findByCode(accountOperationCode)
                .orElseThrow(() -> new UnprocessableOperationException(ErrorEnum.ENTITY_NOT_FOUND));

        RepatriationAccount repatriationAccount = accountOperation.getRepatriationAccount();

        if (repatriationAccount == null) {
            log.error("Repatriation account not found for account operation with code {}", accountOperationCode);
//            throw new UnprocessableOperationException(ErrorEnum.REPATRIATION_ACCOUNT_NOT_FOUND);
            return;
        }

        if (!repatriationAccount.isActive()) {
            log.error("Repatriation account with code {} is not active", repatriationAccount.getCode());
//            throw new UnprocessableOperationException(ErrorEnum.REPATRIATION_ACCOUNT_NOT_ACTIVE);
            return;
        }

        if (accountOperation.isAutoRepatriation()) {

            boolean amountHasReachedThreshold = accountOperation.getBalance() + transactionAmount > accountOperation.getRepatriationThresholdAmount();

            String transType = getType(repatriationAccount);

            // TODO: IMPLEMENT GET FEES FOR REPATRIATION
            Double fees = 0.0;

            if(amountHasReachedThreshold) {
                proceedRepatriation(
                        accountOperation,
                        repatriationAccount,
                        transactionAmount,
                        fees,
                        null,
                        transactionReference,
                        RepatriationMode.AUTO,
                        transType
                    )
                ;
            }

        }

    }

    public void recallRepatriation() {
        log.info("### RepatriationService.recallRepatriation() ###");

        repatriationTransactionRepository.findAllByDone(false)
                .forEach((repatriationTransaction -> {
                    RepatriationRequest repatriationRequest = repatriationRequestRepository.findById(repatriationTransaction.getRepatriationRequestId())
                            .orElseThrow(() -> new UnprocessableOperationException(ErrorEnum.ENTITY_NOT_FOUND));

                    reproceedRepatriation(repatriationRequest);
                }));
    }

    private void proceedRepatriation(AccountOperation accountOperation, RepatriationAccount repatriationAccount, Double amount, Double fees, Long repatriationRequestId, String reference, RepatriationMode repatriationMode, String transType) {
        if (accountOperation.getBalance().compareTo(amount + fees) < 0) {
            log.error("Insufficient funds for repatriation request for repatriation with reference {}", reference);
            throw new UnprocessableOperationException(ErrorEnum.OPERATION_ACCOUNT_INSUFFICIENT_BALANCE);
        }

        Operator operator = Helper.getGabonRightOperator(repatriationAccount.getAccountNumber());

        switchOperator(operator, accountOperation, repatriationAccount, amount, fees, repatriationRequestId, reference, repatriationMode, transType);
    }

    private void reproceedRepatriation(RepatriationRequest repatriationRequest) {
       /* AccountOperation accountOperation = accountOperationRepository.findById(repatriationRequest.getOperationAccountId())
                .orElseThrow(() -> new UnprocessableOperationException(ErrorEnum.ENTITY_NOT_FOUND));

        RepatriationAccount repatriationAccount = repatriationAccountRepository.findById(repatriationRequest.getRepatriationAccountId())
                .orElseThrow(() -> new UnprocessableOperationException(ErrorEnum.ENTITY_NOT_FOUND));

        Operator operator = Helper.getGabonRightOperator(repatriationAccount.getAccountNumber());
        String transType = getType(repatriationAccount);

        switchOperator(operator, accountOperation, repatriationAccount, repatriationRequest.getAmount(), repatriationRequest.getFees(), repatriationRequest.getId(), repatriationRequest.getReference(), RepatriationMode.MANUAL, transType);*/
    }

    private void switchOperator(Operator operator, AccountOperation accountOperation,RepatriationAccount repatriationAccount, Double amount, Double fees, Long repatriationRequestId, String reference, RepatriationMode repatriationMode, String transType) {
        switch (operator) {
            case AIRTEL_MONEY -> {
                DisbursementResponse response = airtelRepatriation(repatriationAccount.getAccountNumber(), amount, reference, transType);
                updateBalanceAndSaveRepatriation(response.getStatus().getIsSuccess(), amount, fees, repatriationRequestId, accountOperation, reference, repatriationMode);
            }
            case MOOV_MONEY -> {
                TransactionMoovResponse response = moovRepatriation(repatriationAccount.getAccountNumber(), amount, reference);
                updateBalanceAndSaveRepatriation(response.getCode().equals(0), amount, fees, repatriationRequestId, accountOperation, reference, repatriationMode);
            }
            case UNKNOWN -> {
                log.error("Operator not found for repatriation request with reference {}", reference);
                throw new UnprocessableOperationException(ErrorEnum.OPERATOR_NOT_FOUND);
            }
        }
    }

    private DisbursementResponse airtelRepatriation(String accountNumber, Double amount, String reference, String transType) {
        DisbursementAirtelRequest disbursementAirtelRequest = DisbursementAirtelRequest.builder()
                .xCountry(Const.GA_COUNTRY)
                .msisdn(accountNumber)
                .currency(Const.XAF_CURRENCY)
                .amount(amount)
                .reference(generateRef())
                .transactionId(reference)
                .type(transType)
                .build();

        return airtelService.disbursement(disbursementAirtelRequest, Const.GA_COUNTRY, Const.XAF_CURRENCY);
    }

    private TransactionMoovResponse moovRepatriation(String accountNumber, Double amount, String reference) {
        TransactionMoovRequest transactionMoovRequest = TransactionMoovRequest.builder()
                .transactionId(generateRef())
                .customerPhoneNumber(accountNumber)
                .amount(amount)
                .merchantReference(reference)
                .currency(Const.XAF_CURRENCY)
                .userInformation(String.format(Const.REPATRIATION, accountNumber))
                .ownerCharge(TransactionCharge.MERCHANT.name())
                .transactionType(TransactionOperation.GIVE_CHANGE)
                .build();

        return moovService.createTransaction(transactionMoovRequest);
    }

    private void updateBalanceAndSaveRepatriation(boolean statusRequest, Double amount, Double fees, Long repatriationId, AccountOperation accountOperation, String repatriationRequestReference, RepatriationMode repatriationMode) {
        if (statusRequest) {
            updateOperationAccountBalance(accountOperation, amount + fees);
            saveRepatriationTransaction(repatriationRequestReference, repatriationId, Const.SUCCESS, repatriationMode);
        } else {
            saveRepatriationTransaction(repatriationRequestReference, repatriationId, Const.FAILED, repatriationMode);
        }
    }

    private void saveRepatriationTransaction(String repatriationRequestReference, Long repatriationRequestId, String status, RepatriationMode repatriationMode) {
        RepatriationTransaction repatriationTransaction = repatriationMapper.toRepatriationTransaction(repatriationRequestId, status, repatriationRequestReference, repatriationMode);
        repatriationTransactionRepository.save(repatriationTransaction);
    }

    private void updateOperationAccountBalance(AccountOperation accountOperation, Double amount) {
        accountOperation.setBalance(accountOperation.getBalance() - amount);
        accountOperationRepository.save(accountOperation);
    }

    private String generateRef() {
        return Helper.generateUniqueTransRef(Const.REPATRIATION_CODE, repatriationRequestRepository.findNextRepatriationRefSeq());
    }

    private String getType(RepatriationAccount repatriationAccount) {
        log.info("#### RepatriationAccountService.getType({}) : Get type ###", repatriationAccount.getId());

        RepatriationOperator operator = repatriationAccount.getRepatriationAccountType().getRepatriationOperator();

        return getTransTypeByOperator(operator, repatriationAccount.getRepatriationAccountType().getRepatriationOperation().getCode());
    }


    private String getTransTypeByOperator(RepatriationOperator operator, String code) {
        log.info("#### RepatriationAccountService.getTransTypeByOperator({}) : Get type ###", operator.getId());

        if ((operator.getName().equals("AIRTEL MONEY") || operator.getName().equals("MOOV MONEY")) && code.equals("B2B"))
            return code;
        else return "B2C";
    }

}
