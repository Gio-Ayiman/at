package pro.bakoai.apipvittransaction.core.exceptions;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;

@Getter
@Setter
@ToString
public class BaseException extends RuntimeException {
    protected ErrorResponse errorResponse;

    public BaseException(String message) {
        super(message);
    }

    public BaseException(int httpStatusCode, int code, String type, String message, String path) {
        this.errorResponse = new ErrorResponse(httpStatusCode, code, type, message, path);
    }

    public BaseException(int code, String type, String message, String path) {
        this.errorResponse = new ErrorResponse(code, type, message, path);
    }

    public BaseException(ErrorResponse errorResponse) {
        this.errorResponse = errorResponse;
    }

    public BaseException(ErrorEnum errorEnum) {
        this.errorResponse = new ErrorResponse(errorEnum.getHttpCode(), errorEnum.getCode(), errorEnum.getType(), errorEnum.getMessage(), null);
    }
}
