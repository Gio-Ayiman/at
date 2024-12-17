package pro.bakoai.apipvittransaction.mappers;

import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.entities.AbstractTransaction;
import pro.bakoai.apipvittransaction.entities.AccountOperation;
import pro.bakoai.apipvittransaction.entities.TransactionTest;
import pro.bakoai.apipvittransaction.entities.TransactionUrl;

@Component
public class TransactionTestMapper {

    public TransactionTest toTransactionTest(AbstractTransaction transaction, AccountOperation accountOperation) {
        boolean isUsed = false;
        boolean isOpened = false;

        if (transaction instanceof TransactionTest) {
            return (TransactionTest) transaction;
        }

        if (transaction instanceof TransactionUrl) {
            isUsed = transaction.getIsUsed();
            isOpened = transaction.getIsOpened();
        }
        

        return TransactionTest.builder()
                .id(transaction.getId())
                .createdAt(transaction.getCreatedAt())
                .updatedAt(transaction.getUpdatedAt())
                .createdBy(transaction.getCreatedBy())
                .updatedBy(transaction.getUpdatedBy())
                .isDeleted(transaction.getIsDeleted())
                .transactionId(transaction.getTransactionId())
                .amount(transaction.getAmount())
                .msisdn(transaction.getMsisdn())
                .transactionId(transaction.getTransactionId())
                .operatorTransactionId(transaction.getOperatorTransactionId())
                .currency(transaction.getCurrency())
                .country(transaction.getCountry())
                .agent(transaction.getAgent())
                .callbackUrl(transaction.getCallbackUrl())
                .failedRedirectionUrl(transaction.getFailedRedirectionUrl())
                .fees(transaction.getFees())
                .freeInfo(transaction.getFreeInfo())
                .operationAccount(transaction.getOperationAccount())
                .accountOperation(accountOperation)
                .status(transaction.getStatus())
                .type(transaction.getType())
                .operator(transaction.getOperator())
                .operation(transaction.getOperation())
                .charge(transaction.getCharge())
                .service(transaction.getService())
                .urlKey(transaction.getUrlKey())
                .expiresAt(transaction.getExpiresAt())
                .isUsed(isUsed)
                .isOpened(isOpened)
                .callbackContentType(transaction.getCallbackContentType())
                .opFees(transaction.getOpFees())
                .amountReversed(transaction.getAmountReversed())
                .amountSentToOperator(transaction.getAmountSentToOperator())
                .opCharge(transaction.getOpCharge())
                .visaReference(transaction.getVisaReference())
                .transactionDate(transaction.getTransactionDate())
                .isMerchantFinalTransaction(transaction.isMerchantFinalTransaction())
                .merchantResponseCode(transaction.getMerchantResponseCode())
                .responseCode(transaction.getResponseCode())
                .build();
    }


    public TransactionTest toTransactionTest(AbstractTransaction transaction) {
        boolean isUsed = false;
        boolean isOpened = false;

        if (transaction instanceof TransactionTest) {
            return (TransactionTest) transaction;
        }

        if (transaction instanceof TransactionUrl) {
            isUsed = transaction.getIsUsed();
            isOpened = transaction.getIsOpened();
        }


        return TransactionTest.builder()
                .id(transaction.getId())
                .createdAt(transaction.getCreatedAt())
                .updatedAt(transaction.getUpdatedAt())
                .createdBy(transaction.getCreatedBy())
                .updatedBy(transaction.getUpdatedBy())
                .isDeleted(transaction.getIsDeleted())
                .transactionId(transaction.getTransactionId())
                .amount(transaction.getAmount())
                .msisdn(transaction.getMsisdn())
                .transactionId(transaction.getTransactionId())
                .operatorTransactionId(transaction.getOperatorTransactionId())
                .currency(transaction.getCurrency())
                .country(transaction.getCountry())
                .agent(transaction.getAgent())
                .callbackUrl(transaction.getCallbackUrl())
                .failedRedirectionUrl(transaction.getFailedRedirectionUrl())
                .fees(transaction.getFees())
                .freeInfo(transaction.getFreeInfo())
                .operationAccount(transaction.getOperationAccount())
                .accountOperation(transaction.getAccountOperation())
                .status(transaction.getStatus())
                .type(transaction.getType())
                .operator(transaction.getOperator())
                .operation(transaction.getOperation())
                .charge(transaction.getCharge())
                .service(transaction.getService())
                .urlKey(transaction.getUrlKey())
                .expiresAt(transaction.getExpiresAt())
                .isUsed(isUsed)
                .isOpened(isOpened)
                .callbackContentType(transaction.getCallbackContentType())
                .opFees(transaction.getOpFees())
                .amountReversed(transaction.getAmountReversed())
                .amountSentToOperator(transaction.getAmountSentToOperator())
                .opCharge(transaction.getOpCharge())
                .visaReference(transaction.getVisaReference())
                .transactionDate(transaction.getTransactionDate())
                .isMerchantFinalTransaction(transaction.isMerchantFinalTransaction())
                .merchantResponseCode(transaction.getMerchantResponseCode())
                .responseCode(transaction.getResponseCode())
                .build();
    }
}
