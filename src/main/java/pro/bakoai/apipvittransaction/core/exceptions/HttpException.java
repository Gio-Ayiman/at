package pro.bakoai.apipvittransaction.core.exceptions;

import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;

public class HttpException extends BaseException {
    public HttpException(ErrorEnum errorEnum) {
        super(errorEnum);
    }
}
