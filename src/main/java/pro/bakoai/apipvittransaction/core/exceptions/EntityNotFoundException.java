package pro.bakoai.apipvittransaction.core.exceptions;


import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;

public class EntityNotFoundException extends BaseException {
    private static final ErrorEnum error = ErrorEnum.ENTITY_NOT_FOUND;

    public EntityNotFoundException(Class<?> entity) {
        super(error.getHttpStatusCode(),error.getCode(), error.getType(), error.getMessage().concat(" : " + entity), null);
    }
}

