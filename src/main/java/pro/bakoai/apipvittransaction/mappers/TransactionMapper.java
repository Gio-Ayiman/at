package pro.bakoai.apipvittransaction.mappers;

import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.consts.Message;
import pro.bakoai.apipvittransaction.entities.*;
import pro.bakoai.apipvittransaction.entities.request.CollectionAirtelRequest;
import pro.bakoai.apipvittransaction.entities.request.DisbursementAirtelRequest;
import pro.bakoai.apipvittransaction.entities.request.TransactionAirtelResponse;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
import pro.bakoai.apipvittransaction.http.entities.GenericResponse;

import java.time.LocalDateTime;

@Component
public class TransactionMapper {

    public Transaction createTransaction(TransactionRequest request, String createdBy) {
        if (request == null) {
            return null;
        }


        return Transaction.builder()
                .createdBy(createdBy)
                .updatedBy(createdBy)
                .agent(request.getTransAgent())
                .callbackUrl(request.getTransCallbackUrl())
                .redirectionUrl(request.getTransRedirectionUrl())
                .failedRedirectionUrl(request.getTransFailedRedirectionUrl())
                .charge(request.getTransCharge())
                .fees(request.getTransFees())
                .freeInfo(request.getTransFree())
                .transactionId(request.getTransRef())
                .referenceId(request.getTransRef())
                .amount(request.getTransAmount())
                .msisdn(request.getTransMsisdn())
                .currency(request.getTransCurrency())
                .operation(request.getTransOperation())
                .operationAccount(request.getTransAccountOperation())
                .operator(request.getTransOperator())
                .type(request.getTransType())
                .status(TransactionStatus.PENDING)
                .country(request.getTransCountry())
                .isDeleted(Boolean.FALSE)
                .build();
    }

    public Transaction updateTransactionStatus(Transaction transaction, TransactionStatus status, String updatedBy) {
        if (transaction == null) {
            return null;
        }

        transaction.setStatus(status);
        transaction.setUpdatedBy(updatedBy);
        transaction.setUpdatedAt(LocalDateTime.now());

        return transaction;
    }

    public CollectionAirtelRequest toCollectionAirtelRequest(Transaction transaction, String country) {
        if (transaction == null) {
            return null;
        }

        return CollectionAirtelRequest.builder()
                .msisdn(transaction.getMsisdn())
                .reference(transaction.getReferenceId())
                .amount(transaction.getAmount())
                .currency(transaction.getCurrency())
                .country(country)
                .build();
    }

    public DisbursementAirtelRequest toDisbursementAirtelRequest(Transaction transaction, String country) {
        if (transaction == null) {
            return null;
        }

        return DisbursementAirtelRequest.builder()
                .msisdn(transaction.getMsisdn())
                .reference(transaction.getReferenceId())
                .amount(transaction.getAmount())
                .currency(transaction.getCurrency())
                .xCountry(country)
                .transactionId(transaction.getTransactionId())
                .type(transaction.getType().name())
                .build();
    }

    public TransactionInstantResponse toTransactionResponse(GenericResponse response, String accountOperation, String reference, Operator operator, TransactionOperation type) {
        if (response == null) {
            return null;
        }

        return TransactionInstantResponse.builder()
                .status(type == TransactionOperation.MONNAIE ? (response.getStatus().getIsSuccess() ? TransactionStatus.SUCCESS : TransactionStatus.FAILED) : TransactionStatus.PENDING)
                .message(type == TransactionOperation.MONNAIE ? response.getStatus().getMessage() : Message.PAYMENT_PENDING)
                .referenceId(reference)
                .operationAccount(accountOperation)
                .operator(operator)
                .build();
    }

    public TransactionRequest toTransactionRequest(TransactionFinal transactionFinal) {
        if (transactionFinal == null) {
            return null;
        }

        return TransactionRequest.builder()
                .createdDate(transactionFinal.getCreatedAt())
                .createdBy(transactionFinal.getCreatedBy())
                .updatedBy(transactionFinal.getUpdatedBy())
                .transRef(transactionFinal.getReferenceId())
                .transAmount(transactionFinal.getAmount())
                .transMsisdn(transactionFinal.getMsisdn())
                .transCurrency(transactionFinal.getCurrency())
                .transCountry(transactionFinal.getCountry())
                .transAgent(transactionFinal.getAgent())
                .transCallbackUrl(transactionFinal.getCallbackUrl())
                .transFailedRedirectionUrl(transactionFinal.getFailedRedirectionUrl())
                .transRedirectionUrl(transactionFinal.getRedirectionUrl())
                .transFees(transactionFinal.getFees())
                .transFree(transactionFinal.getFreeInfo())
                .transAccountOperation(transactionFinal.getOperationAccount())
                .transStatus(transactionFinal.getStatus())
                .transType(transactionFinal.getType())
                .transOperator(transactionFinal.getOperator())
                .transOperation(transactionFinal.getOperation())
                .transCharge(transactionFinal.getCharge())
                .build();
    }

    public TransactionRequest toTransactionRequest(Transaction transaction) {
        if (transaction == null) {
            return null;
        }

        return TransactionRequest.builder()
                .createdDate(transaction.getCreatedAt())
                .createdBy(transaction.getCreatedBy())
                .updatedBy(transaction.getUpdatedBy())
                .transRef(transaction.getReferenceId())
                .transAmount(transaction.getAmount())
                .transMsisdn(transaction.getMsisdn())
                .transCurrency(transaction.getCurrency())
                .transCountry(transaction.getCountry())
                .transAgent(transaction.getAgent())
                .transCallbackUrl(transaction.getCallbackUrl())
                .transFailedRedirectionUrl(transaction.getFailedRedirectionUrl())
                .transRedirectionUrl(transaction.getRedirectionUrl())
                .transFees(transaction.getFees())
                .transFree(transaction.getFreeInfo())
                .transAccountOperation(transaction.getOperationAccount())
                .transStatus(transaction.getStatus())
                .transType(transaction.getType())
                .transOperator(transaction.getOperator())
                .transOperation(transaction.getOperation())
                .transCharge(transaction.getCharge())
                .build();
    }

    public TransactionRequest toTransactionRequest(TransactionHistory transactionHistory) {
        if (transactionHistory == null) {
            return null;
        }

        return TransactionRequest.builder()
                .createdDate(transactionHistory.getCreatedAt())
                .createdBy(transactionHistory.getCreatedBy())
                .updatedBy(transactionHistory.getUpdatedBy())
                .transRef(transactionHistory.getReferenceId())
                .transAmount(transactionHistory.getAmount())
                .transMsisdn(transactionHistory.getMsisdn())
                .transCurrency(transactionHistory.getCurrency())
                .transCountry(transactionHistory.getCountry())
                .transAgent(transactionHistory.getAgent())
                .transCallbackUrl(transactionHistory.getCallbackUrl())
                .transFailedRedirectionUrl(transactionHistory.getFailedRedirectionUrl())
                .transRedirectionUrl(transactionHistory.getRedirectionUrl())
                .transFees(transactionHistory.getFees())
                .transFree(transactionHistory.getFreeInfo())
                .transAccountOperation(transactionHistory.getOperationAccount())
                .transStatus(transactionHistory.getStatus())
                .transType(transactionHistory.getType())
                .transOperator(transactionHistory.getOperator())
                .transOperation(transactionHistory.getOperation())
                .transCharge(transactionHistory.getCharge())
                .build();
    }


    public TransactionFinal toTransactionFinal(Transaction transaction) {
        if (transaction == null) {
            return null;
        }

        return TransactionFinal.builder()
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
                .operationAccount(transaction.getOperationAccount())
                .status(transaction.getStatus())
                .type(transaction.getType())
                .operator(transaction.getOperator())
                .operation(transaction.getOperation())
                .charge(transaction.getCharge())
                .build();

    }

    public TransactionHistory toTransactionHistory(TransactionFinal transaction) {
        if (transaction == null) {
            return null;
        }

        return TransactionHistory.builder()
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
                .operationAccount(transaction.getOperationAccount())
                .status(transaction.getStatus())
                .type(transaction.getType())
                .operator(transaction.getOperator())
                .operation(transaction.getOperation())
                .charge(transaction.getCharge())
                .build();
    }


    /*public DisbursementAirtelRequest toDisbursementAirtelRequest(TransactionRequest request, String country) {
        if (request == null) {
            return null;
        }

        return DisbursementAirtelRequest.builder()
                .msisdn(request.getTransMsisdn())
                .reference(request.getTransRef())
                .amount(request.getTransAmount())
                .currency(request.getCurrency())
                .country(country)
                .build();
    }*/

    private Operator switchOperator(Operator operator) {
        return switch (operator) {
            case AIRTEL_MONEY -> Operator.AIRTEL_MONEY;
            case MOOV_MONEY -> Operator.MOOV_MONEY;
            case VISA -> Operator.VISA;
            case PAYPAL -> Operator.PAYPAL;
        };
    }
}
