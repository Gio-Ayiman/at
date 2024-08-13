package pro.bakoai.apipvittransaction.core.exceptions;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Set;

@Getter @Setter
@JsonPropertyOrder({"timestamp", "status_code", "error", "message", "messages", "path"})
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@Builder
@AllArgsConstructor
public class ErrorResponse {
    @Schema(name = "timestamp", description = "The time the error occurred", example = "2021-09-01T12:00:00")
//    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy hh:mm:ss")
    @JsonIgnore
    private LocalDateTime dateTime;

    @JsonIgnore
    private int httpStatusCode;

    @JsonProperty(value = "status_code")
    private int errorCode;

    private String error;
    private String message;
    private String path;

    @JsonProperty(value = "messages")
    private Set<String> validationErrors;
    private Map<String, String> errors;

    public ErrorResponse(int httpStatusCode, int code, String error, String message, String path) {
        this.dateTime = LocalDateTime.now();
        this.httpStatusCode = httpStatusCode;
        this.errorCode = code;
        this.error = error;
        this.message = message;
        this.path = path;
    }

    public ErrorResponse() {
        this.dateTime = LocalDateTime.now();
    }

    public ErrorResponse(int code, String type, String message, String path) {
        this.dateTime = LocalDateTime.now();
        this.errorCode = code;
        this.error = type;
        this.message = message;
        this.path = path;
    }

    public ErrorResponse(ErrorEnum errorEnum) {
        this.dateTime = LocalDateTime.now();
        this.errorCode = errorEnum.getHttpStatusCode();
        this.error = errorEnum.getType();
        this.message = errorEnum.getMessage();
    }

    @Override
    public String toString() {
        return "#### ERROR. ErrorResponse{" +
                "timestamp=" + dateTime +
                ", statusCode=" + errorCode +
                ", error='" + error + '\'' +
                ", message='" + message + '\'' +
                ", path='" + path + '\'' +
                '}';
    }
}

