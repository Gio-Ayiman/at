package pro.bakoai.apipvittransaction.core.exceptions;


import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;

public class NoSuchFileException extends BaseException {
    private static final ErrorEnum error = ErrorEnum.NO_SUCH_FILE;

    public NoSuchFileException(String message) {
        super(error.getCode(), error.getType(), message, null);
    }

    public NoSuchFileException(ErrorEnum error, String nomFichier) {
        super(error.getCode(), error.getType(), error.getMessage().concat(" avec ce nom : ").concat(nomFichier), null);
    }

    public NoSuchFileException(ErrorEnum error) {
        super(error.getCode(), error.getType(), error.getMessage(), null);
    }
}
