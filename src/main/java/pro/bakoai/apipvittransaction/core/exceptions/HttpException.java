package pro.bakoai.apipvittransaction.core.exceptions;

import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;

public class HttpException extends BaseException {
    public HttpException(int code, String type, String message, String path) {
        super(code, type, message, path);
    }

    public HttpException(ErrorEnum errorEnum) {
        super(errorEnum);
    }
}
