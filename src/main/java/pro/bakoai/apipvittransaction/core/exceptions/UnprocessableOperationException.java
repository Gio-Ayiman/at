package pro.bakoai.apipvittransaction.core.exceptions;

import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
public class UnprocessableOperationException extends BaseException {
    private static final ErrorEnum error = ErrorEnum.UNPROCESSABLE_OPERATION;
    public UnprocessableOperationException(String message) {
        super(error.getCode(), error.getType(), message, null);
    }

    public UnprocessableOperationException(ErrorEnum error) {
        super(error.getCode(), error.getType(), error.getMessage(), null);
    }

    public UnprocessableOperationException(ErrorEnum error, String message) {
        super(error.getHttpCode(), error.getCode(), error.getType(), String.format(error.getMessage(), message), null);
    }
    public UnprocessableOperationException(ErrorResponse errorResponse) {
        super(errorResponse);
    }
}
