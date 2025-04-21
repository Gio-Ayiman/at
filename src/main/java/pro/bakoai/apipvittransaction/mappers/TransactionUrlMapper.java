package pro.bakoai.apipvittransaction.mappers;

import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.consts.Environment;
import pro.bakoai.apipvittransaction.entities.*;
import pro.bakoai.apipvittransaction.entities.request.CollectionAirtelRequest;

@Component
public class TransactionUrlMapper {
    public TransactionUrl toTransactionUrl(Transaction transaction, String failedRedirectionUrl, String redirectionUrl, AccountOperation accountOperation) {
        if (transaction == null) {
            return null;
        }

        return TransactionUrl.builder()
                .id(transaction.getId())
                .createdAt(transaction.getCreatedAt())
                .createdBy(transaction.getCreatedBy())
                .updatedAt(transaction.getUpdatedAt())
                .updatedBy(transaction.getUpdatedBy())
                .isDeleted(transaction.getIsDeleted())
                .amount(transaction.getAmount())
                .msisdn(transaction.getMsisdn())
                .transactionId(transaction.getTransactionId())
                .currency(transaction.getCurrency())
                .country(transaction.getCountry())
                .agent(transaction.getAgent())
                .callbackUrlCode(transaction.getCallbackUrlCode())
                .callbackUrl(transaction.getCallbackUrl())
                .failedRedirectionUrlCode(transaction.getFailedRedirectionUrlCode())
                .redirectionUrlCode(transaction.getRedirectionUrlCode())
                .failedRedirectionUrl(failedRedirectionUrl)
                .redirectionUrl(redirectionUrl)
                .fees(transaction.getFees())
                .freeInfo(transaction.getFreeInfo())
                .operationAccount(transaction.getOperationAccount())
                .operatorTransactionId(transaction.getOperatorTransactionId())
                .status(transaction.getStatus())
                .type(transaction.getType())
                .operator(transaction.getOperator())
                .operation(transaction.getOperation())
                .charge(transaction.getCharge())
                .opCharge(transaction.getOpCharge())
                .service(transaction.getService())
                .callbackContentType(transaction.getCallbackContentType())
                .accountOperation(accountOperation)
                .transactionDate(transaction.getTransactionDate())
                .merchantFinalTransaction(transaction.isMerchantFinalTransaction())
                .merchantResponseCode(transaction.getMerchantResponseCode())
                .responseCode(transaction.getResponseCode())
                .build();
    }

    public TransactionUrl toTransactionUrl(Transaction transaction, String failedRedirectionUrl, String redirectionUrl) {
        if (transaction == null) {
            return null;
        }

        return TransactionUrl.builder()
                .id(transaction.getId())
                .createdAt(transaction.getCreatedAt())
                .createdBy(transaction.getCreatedBy())
                .updatedAt(transaction.getUpdatedAt())
                .updatedBy(transaction.getUpdatedBy())
                .isDeleted(transaction.getIsDeleted())
                .amount(transaction.getAmount())
                .msisdn(transaction.getMsisdn())
                .transactionId(transaction.getTransactionId())
                .currency(transaction.getCurrency())
                .country(transaction.getCountry())
                .agent(transaction.getAgent())
                .callbackUrlCode(transaction.getCallbackUrlCode())
                .callbackUrl(transaction.getCallbackUrl())
                .failedRedirectionUrlCode(transaction.getFailedRedirectionUrlCode())
                .redirectionUrlCode(transaction.getRedirectionUrlCode())
                .failedRedirectionUrl(failedRedirectionUrl)
                .redirectionUrl(redirectionUrl)
                .fees(transaction.getFees())
                .freeInfo(transaction.getFreeInfo())
                .operationAccount(transaction.getOperationAccount())
                .operatorTransactionId(transaction.getOperatorTransactionId())
                .status(transaction.getStatus())
                .type(transaction.getType())
                .operator(transaction.getOperator())
                .operation(transaction.getOperation())
                .charge(transaction.getCharge())
                .opCharge(transaction.getOpCharge())
                .service(transaction.getService())
                .callbackContentType(transaction.getCallbackContentType())
                .accountOperation(transaction.getAccountOperation())
                .transactionDate(transaction.getTransactionDate())
                .merchantFinalTransaction(transaction.isMerchantFinalTransaction())
                .merchantResponseCode(transaction.getMerchantResponseCode())
                .responseCode(transaction.getResponseCode())
                .amountSentToOperator(transaction.getAmountSentToOperator())
                .amountReversed(transaction.getAmountReversed())
                .build();
    }

    public Transaction toTransaction(TransactionUrl transactionUrl) {
        if (transactionUrl == null) {
            return null;
        }

        return Transaction.builder()
                .id(transactionUrl.getId())
                .createdAt(transactionUrl.getCreatedAt())
                .createdBy(transactionUrl.getCreatedBy())
                .expiresAt(transactionUrl.getExpiresAt())
                .updatedAt(transactionUrl.getUpdatedAt())
                .updatedBy(transactionUrl.getUpdatedBy())
                .isDeleted(transactionUrl.getIsDeleted())
                .amount(transactionUrl.getAmount())
                .msisdn(transactionUrl.getMsisdn())
                .transactionId(transactionUrl.getTransactionId())
                .currency(transactionUrl.getCurrency())
                .country(transactionUrl.getCountry())
                .agent(transactionUrl.getAgent())
                .callbackUrl(transactionUrl.getCallbackUrl())
                .failedRedirectionUrl(transactionUrl.getFailedRedirectionUrl())
                .redirectionUrl(transactionUrl.getRedirectionUrl())
                .callbackUrlCode(transactionUrl.getCallbackUrlCode())
                .failedRedirectionUrlCode(transactionUrl.getFailedRedirectionUrlCode())
                .redirectionUrlCode(transactionUrl.getRedirectionUrlCode())
                .fees(transactionUrl.getFees())
                .opFees(transactionUrl.getOpFees())
                .freeInfo(transactionUrl.getFreeInfo())
                .operationAccount(transactionUrl.getOperationAccount())
                .accountOperation(transactionUrl.getAccountOperation())
                .operatorTransactionId(transactionUrl.getOperatorTransactionId())
                .status(transactionUrl.getStatus())
                .type(transactionUrl.getType())
                .operator(transactionUrl.getOperator())
                .operation(transactionUrl.getOperation())
                .charge(transactionUrl.getCharge())
                .opCharge(transactionUrl.getOpCharge())
                .service(transactionUrl.getService())
                .urlKey(transactionUrl.getUrlKey())
                .callbackContentType(transactionUrl.getCallbackContentType())
                .isUsed(transactionUrl.getIsUsed())
                .isOpened(transactionUrl.getIsOpened())
                .transactionDate(transactionUrl.getTransactionDate())
                .merchantFinalTransaction(transactionUrl.isMerchantFinalTransaction())
                .merchantResponseCode(transactionUrl.getMerchantResponseCode())
                .responseCode(transactionUrl.getResponseCode())
                .amountSentToOperator(transactionUrl.getAmountSentToOperator())
                .amountReversed(transactionUrl.getAmountReversed())
                .visaReference(transactionUrl.getVisaReference())
                .realOperatorTransactionId(transactionUrl.getRealOperatorTransactionId())
                .build();
    }

    public TransactionTest toTransactionTest(TransactionUrl transactionUrl) {
        if (transactionUrl == null) {
            return null;
        }

        return TransactionTest.builder()
                .id(transactionUrl.getId())
                .createdAt(transactionUrl.getCreatedAt())
                .createdBy(transactionUrl.getCreatedBy())
                .expiresAt(transactionUrl.getExpiresAt())
                .updatedAt(transactionUrl.getUpdatedAt())
                .updatedBy(transactionUrl.getUpdatedBy())
                .isDeleted(transactionUrl.getIsDeleted())
                .amount(transactionUrl.getAmount())
                .msisdn(transactionUrl.getMsisdn())
                .transactionId(transactionUrl.getTransactionId())
                .currency(transactionUrl.getCurrency())
                .country(transactionUrl.getCountry())
                .agent(transactionUrl.getAgent())
                .callbackUrl(transactionUrl.getCallbackUrl())
                .failedRedirectionUrl(transactionUrl.getFailedRedirectionUrl())
                .redirectionUrl(transactionUrl.getRedirectionUrl())
                .callbackUrlCode(transactionUrl.getCallbackUrlCode())
                .failedRedirectionUrlCode(transactionUrl.getFailedRedirectionUrlCode())
                .redirectionUrlCode(transactionUrl.getRedirectionUrlCode())
                .fees(transactionUrl.getFees())
                .freeInfo(transactionUrl.getFreeInfo())
                .operationAccount(transactionUrl.getOperationAccount())
                .accountOperation(transactionUrl.getAccountOperation())
                .operatorTransactionId(transactionUrl.getOperatorTransactionId())
                .status(transactionUrl.getStatus())
                .type(transactionUrl.getType())
                .operator(transactionUrl.getOperator())
                .operation(transactionUrl.getOperation())
                .charge(transactionUrl.getCharge())
                .opCharge(transactionUrl.getOpCharge())
                .service(transactionUrl.getService())
                .urlKey(transactionUrl.getUrlKey())
                .callbackContentType(transactionUrl.getCallbackContentType())
                .isUsed(transactionUrl.getIsUsed())
                .isOpened(transactionUrl.getIsOpened())
                .transactionDate(transactionUrl.getTransactionDate())
                .merchantFinalTransaction(transactionUrl.isMerchantFinalTransaction())
                .merchantResponseCode(transactionUrl.getMerchantResponseCode())
                .responseCode(transactionUrl.getResponseCode())
                .amountReversed(transactionUrl.getAmountReversed())
                .amountSentToOperator(transactionUrl.getAmountSentToOperator())
                .build();
    }

    public CollectionAirtelRequest toCollectionAirtelRequest(AbstractTransaction transactionUrl, Double amount) {
        if (transactionUrl == null) {
            return null;
        }

        return CollectionAirtelRequest.builder()
                .amount(amount)
                .currency(transactionUrl.getCurrency())
                .country(transactionUrl.getCountry())
                .msisdn(transactionUrl.getMsisdn())
                .reference(transactionUrl.getOperatorTransactionId())
                .build();
    }

    public TransactionUrlResponse toTransactionUrlResponse(AbstractTransaction transactionUrl,boolean isUsed, boolean isOpened) {
        if (transactionUrl == null) {
            return null;
        }

        return TransactionUrlResponse.builder()
                .referenceId(transactionUrl.getTransactionId())
                .urlKey(transactionUrl.getUrlKey())
                .amount(transactionUrl.getAmount())
                .currency(transactionUrl.getCurrency())
                .isUsed(isUsed)
                .isOpened(isOpened)
                .service(transactionUrl.getService())
                .callbackUrl(transactionUrl.getCallbackUrl())
                .customerAccountNumber(transactionUrl.getMsisdn())
                .internalReference(transactionUrl.getOperatorTransactionId())
                .merchantNickname(transactionUrl.getAccountOperation().getMerchant().getNickname())
                .isTest(transactionUrl.getAccountOperation().getEnvironment().equals(Environment.TEST))
                .accountOperationCode(transactionUrl.getAccountOperation().getCode())
                .build();
    }

    public TransactionUrlResponse toTransactionUrlResponseForVisa(TransactionUrl transactionUrl, Double finalAmount,boolean isUsed, boolean isOpened) {
        if (transactionUrl == null) {
            return null;
        }

        return TransactionUrlResponse.builder()
                .referenceId(transactionUrl.getTransactionId())
                .urlKey(transactionUrl.getUrlKey())
                .amount(finalAmount)
                .currency(transactionUrl.getCurrency())
                .isUsed(isUsed)
                .isOpened(isOpened)
                .service(transactionUrl.getService())
                .callbackUrl(transactionUrl.getCallbackUrl())
                .customerAccountNumber(transactionUrl.getMsisdn())
                .internalReference(transactionUrl.getOperatorTransactionId())
                .isTest(transactionUrl.getAccountOperation().getEnvironment().equals(Environment.TEST))
                .visaUrl(transactionUrl.getVisaUrl())
                .build();
    }

    public FeesResponse toFeesResponse(Double amount, Double fees) {
        return FeesResponse.builder()
                .finalAmount(amount + fees)
                .fees(fees)
                .build();
    }
}
