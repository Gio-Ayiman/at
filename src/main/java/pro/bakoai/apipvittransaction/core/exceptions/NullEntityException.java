package pro.bakoai.apipvittransaction.core.exceptions;


import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;

import java.util.Arrays;

public class NullEntityException extends BaseException {
    private static final ErrorEnum error = ErrorEnum.NULL_ENTITY;


    public NullEntityException(Class<?>... entity) {
        super(error.getCode(), error.getType(), error.getMessage().concat(" : " + Arrays.toString(entity)), null);
    }

    public NullEntityException() {
        super(error.getCode(), error.getType(), error.getMessage(), null);
    }
}

