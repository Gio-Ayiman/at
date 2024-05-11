package pro.bakoai.apipvittransaction.mappers;

import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.entities.Transaction;
import pro.bakoai.apipvittransaction.entities.TransactionUrl;
import pro.bakoai.apipvittransaction.entities.TransactionUrlResponse;

@Component
public class TransactionUrlMapper {
    public TransactionUrl toTransactionUrl(Transaction transaction) {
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
                .referenceId(transaction.getReferenceId())
                .amount(transaction.getAmount())
                .msisdn(transaction.getMsisdn())
                .transactionId(transaction.getTransactionId())
                .currency(transaction.getCurrency())
                .country(transaction.getCountry())
                .agent(transaction.getAgent())
                .callbackUrl(transaction.getCallbackUrl())
                .failedRedirectionUrl(transaction.getFailedRedirectionUrl())
                .redirectionUrl(transaction.getRedirectionUrl())
                .fees(transaction.getFees())
                .freeInfo(transaction.getFreeInfo())
                .operationAccount(transaction.getOperationAccount())
                .operatorTransactionId(transaction.getOperatorTransactionId())
                .status(transaction.getStatus())
                .type(transaction.getType())
                .operator(transaction.getOperator())
                .operation(transaction.getOperation())
                .charge(transaction.getCharge())
                .service(transaction.getService())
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
                .referenceId(transactionUrl.getReferenceId())
                .amount(transactionUrl.getAmount())
                .msisdn(transactionUrl.getMsisdn())
                .transactionId(transactionUrl.getTransactionId())
                .currency(transactionUrl.getCurrency())
                .country(transactionUrl.getCountry())
                .agent(transactionUrl.getAgent())
                .callbackUrl(transactionUrl.getCallbackUrl())
                .failedRedirectionUrl(transactionUrl.getFailedRedirectionUrl())
                .redirectionUrl(transactionUrl.getRedirectionUrl())
                .fees(transactionUrl.getFees())
                .freeInfo(transactionUrl.getFreeInfo())
                .operationAccount(transactionUrl.getOperationAccount())
                .operatorTransactionId(transactionUrl.getOperatorTransactionId())
                .status(transactionUrl.getStatus())
                .type(transactionUrl.getType())
                .operator(transactionUrl.getOperator())
                .operation(transactionUrl.getOperation())
                .charge(transactionUrl.getCharge())
                .service(transactionUrl.getService())
                .urlKey(transactionUrl.getUrlKey())
                .build();
    }

    public TransactionUrlResponse toTransactionUrlResponse(TransactionUrl transactionUrl) {
        if (transactionUrl == null) {
            return null;
        }

        return TransactionUrlResponse.builder()
                .referenceId(transactionUrl.getReferenceId())
                .urlKey(transactionUrl.getUrlKey())
                .operator(transactionUrl.getOperator())
                .amount(transactionUrl.getAmount())
                .finalAmount(transactionUrl.getAmount() + transactionUrl.getFees())
                .currency(transactionUrl.getCurrency())
                .fees(transactionUrl.getFees())
                .build();
    }
}
