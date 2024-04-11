package pro.bakoai.apipvittransaction.core.exceptions.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ErrorEnum {
    // SYSTEM EXCEPTION
    INTERNAL_SERVER_ERROR(500, "InternalServerError", "An internal server error occurred"),
    NULL_ENTITY(1000, "NullEntityException", "The entity passed is null"),
    ENTITY_NOT_FOUND(1001, "EntityNotFoundException", "The entity passed is not found"),
    UNPROCESSABLE_OPERATION(1002, "UnprocessableOperationException", null),
    CONSTRAINT_VIOLATION(1003, "ConstraintViolationException", null),
    HTTP_EXCEPTION(1004, "HttpException", "An error occurred while processing the request"),
    NO_SUCH_FILE(1005, "NoSuchFileException", "Aucun fichier trouvé"),
    PROVIDER_EXCEPTION(1006, "ProviderException", "An error occured please contact support"),
    JSON_CONVERSION_EXCEPTION(1007, "ConversionException", "Cannot convert %s into json"),

    REFERENCE_ALREADY_EXISTS(100000, "ReferenceAlreadyExistsException", "The reference identifier %s already exists"),
    AMBIGUOUS_TRANSACTION(100001, "AmbigousTransactionException", "The transaction is ambigous");


    private final int code;
    private final String type;
    private final String message;
}
