package pro.bakoai.apipvittransaction.core.exceptions;

import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;

public class ExistingTransactionReferenceException extends BaseException {
    private static final ErrorEnum error = ErrorEnum.TRANSACTION_REFERENCE_ALREADY_EXISTS;
    public ExistingTransactionReferenceException(String reference) {
        super(error.getHttpStatusCode(), error.getCode(), error.getType(), String.format(error.getMessage(), reference), null);
        System.out.println("Info === " + String.format(error.getMessage(), reference));
    }
}
