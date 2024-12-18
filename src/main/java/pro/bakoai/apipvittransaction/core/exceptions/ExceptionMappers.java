package pro.bakoai.apipvittransaction.core.exceptions;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Slf4j
@RestControllerAdvice
public class ExceptionMappers {

    @ExceptionHandler(value = BaseException.class)
    protected ResponseEntity<ErrorResponse> mapException(BaseException e, HttpServletRequest request) {
        ErrorResponse error = e.errorResponse;
        error.setPath(request.getRequestURI());

        log.error("### ERROR {}", e.getMessage());

        return ResponseEntity
                .status(error.getHttpStatusCode())
                .body(error);
    }

    @ExceptionHandler(value = Exception.class)
    protected ResponseEntity<ErrorResponse> mapException(Throwable e, HttpServletRequest request) {
        ErrorEnum errorEnum = ErrorEnum.INTERNAL_SERVER_ERROR;

        printTrace(e);

        ErrorResponse error = ErrorResponse.builder()
                .dateTime(LocalDateTime.now())
                .httpStatusCode(errorEnum.getHttpStatusCode())
                .errorCode(errorEnum.getCode())
                .error(errorEnum.getType())
                .message(errorEnum.getMessage())
                .path(request.getRequestURI())
                .build();

        return ResponseEntity.status(errorEnum.getHttpStatusCode())
                .body(error);
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleMethodeArgumentNotValid(MethodArgumentNotValidException e, HttpServletRequest request) {
        ErrorEnum errorEnum = ErrorEnum.CONSTRAINT_VIOLATION;
        Set<String> validationErrors = new HashSet<>();

        e.getBindingResult().getAllErrors()
                .forEach(error -> validationErrors.add(error.getDefaultMessage()));

        ErrorResponse error = ErrorResponse.builder()
                .dateTime(LocalDateTime.now())
                .error(errorEnum.getType())
                .errorCode(errorEnum.getCode())
                .validationErrors(validationErrors)
                .path(request.getRequestURI())
                .build();

        printTrace(e);

        return ResponseEntity
                .status(errorEnum.getHttpStatusCode())
                .body(error);
    }



    private void printTrace(Throwable exception) {
        String trace = ExceptionUtils.getStackTrace(exception);
        log.error(trace);
    }


}