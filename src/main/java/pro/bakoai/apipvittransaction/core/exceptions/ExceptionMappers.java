package pro.bakoai.apipvittransaction.core.exceptions;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;

import java.util.List;

@ControllerAdvice
@Slf4j
public class ExceptionMappers extends ResponseEntityExceptionHandler {

    @ExceptionHandler(value = BaseException.class)
    protected ResponseEntity<ErrorResponse> mapException(BaseException e, HttpServletRequest request) {
        ErrorResponse errorResponse = e.errorResponse;
        errorResponse.setPath(request.getRequestURI());

        log.error(errorResponse.toString());
        e.printStackTrace();

        return new ResponseEntity<>(errorResponse, HttpStatusCode.valueOf(e.errorResponse.getStatusCode()));
    }

    /*@ExceptionHandler(value = Exception.class)
    protected ResponseEntity<ErrorResponse> mapException(Exception e, HttpServletRequest request) {
        ErrorEnum errorEnum = ErrorEnum.INTERNAL_SERVER_ERROR;
        log.error(e.getMessage());
        log.error(String.valueOf(e));
        e.printStackTrace();

        ErrorResponse error = new ErrorResponse(errorEnum.getCode(), errorEnum.getType(), e.getMessage(), request.getRequestURI());

        return new ResponseEntity<>(error, HttpStatusCode.valueOf(error.getStatusCode()));
    }*/

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        ErrorEnum errorEnum = ErrorEnum.CONSTRAINT_VIOLATION;

        List<ErrorResponse> responses = ex.getBindingResult().getFieldErrors()
                .stream()
                .map(error -> new ErrorResponse(errorEnum.getCode(), errorEnum.getType(), error.getDefaultMessage(), request.getContextPath()))
                .toList();

        responses.forEach(response -> log.error(response.toString()));

        return new ResponseEntity<>(responses, HttpStatusCode.valueOf(400));
    }



    /*@Context
    private UriInfo uriInfo;

    @Inject
    ErrorEntityService errorService;

    @ServerExceptionMapper
    public Response mapException(ConstraintViolationException e) {
        ErrorEnum errorEnum = ErrorEnum.CONSTRAINT_VIOLATION;
        List<ErrorResponse> responses = e.getConstraintViolations()
                .stream()
                .map(constraintViolation -> new ErrorResponse(errorEnum.getCode(), errorEnum.getType(), constraintViolation.getMessage(), uriInfo.getPath()))
                .collect(Collectors.toList());

        responses.forEach(errorService::save);

        return Response.airtelStatusResponse(Response.AirtelStatusResponse.BAD_REQUEST).entity(responses).build();
    }

    @ServerExceptionMapper
    public Response mapException(NullEntityException e) {
        ErrorResponse error = e.errorResponse;
        error.setPath(uriInfo.getPath());
        errorService.save(error);

        return Response.airtelStatusResponse(Response.AirtelStatusResponse.INTERNAL_SERVER_ERROR).entity(error).build();
    }

    @ServerExceptionMapper
    public Response mapException(UnprocessableOperationException e) {
        ErrorResponse error = e.errorResponse;
        error.setPath(uriInfo.getPath());
        errorService.save(error);

        return Response.airtelStatusResponse(Response.AirtelStatusResponse.BAD_REQUEST).entity(error).build();
    }

    @ServerExceptionMapper
    public Response mapException(HttpException e) {
        ErrorResponse error = e.errorResponse;
        error.setPath(uriInfo.getPath());
        errorService.save(error);

        return Response.airtelStatusResponse(Response.AirtelStatusResponse.INTERNAL_SERVER_ERROR).entity(error).build();
    }

    @ServerExceptionMapper
    public Response mapException(EntityNotFoundException e) {
        ErrorResponse error = e.errorResponse;
        error.setPath(uriInfo.getPath());
        errorService.save(error);

        return Response.airtelStatusResponse(Response.AirtelStatusResponse.INTERNAL_SERVER_ERROR).entity(error).build();
    }

    @ServerExceptionMapper
    public Response mapException(NoSuchFileException e) {
        ErrorResponse error = e.errorResponse;
        error.setPath(uriInfo.getPath());
        errorService.save(error);

        return Response.airtelStatusResponse(Response.AirtelStatusResponse.INTERNAL_SERVER_ERROR).entity(error).build();
    }

    @ServerExceptionMapper
    public Response mapThrowable(Throwable e) {
        ErrorEnum errorEnum = ErrorEnum.INTERNAL_SERVER_ERROR;
        Log.error(e.getMessage());
        e.printStackTrace();

        ErrorResponse error = new ErrorResponse(errorEnum.getCode(), errorEnum.getType(), e.getMessage(), uriInfo.getPath());
        errorService.save(error);

        return Response.airtelStatusResponse(Response.AirtelStatusResponse.INTERNAL_SERVER_ERROR).entity(error).build();
    }*/
}