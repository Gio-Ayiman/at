package pro.bakoai.apipvittransaction.core.exceptions;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;

import java.time.LocalDateTime;
@Getter @Setter
public class ErrorResponse {
    @Schema(name = "timestamp", description = "The time the error occurred", example = "2021-09-01T12:00:00")
    private LocalDateTime timestamp;

    @Schema(name = "statusCode", description = "Status code of the response", examples = {"200", "400", "401", "403", "404", "500"})
    private int statusCode;

    @Schema(name = "error", description = "Type of error", example = "Internal Server Error")
    private String error;

    @Schema(name = "message", description = "Message", example = "Error occurred while processing request")
    private String message;

    @Schema(name = "path", description = "Path of the request", example = "/aa/v1/transactions/1234567890")
    private String path;

    public ErrorResponse(int code, String error, String message, String path) {
        this.timestamp = LocalDateTime.now();
        this.statusCode = code;
        this.error = error;
        this.message = message;
        this.path = path;
    }

    public ErrorResponse() {
        this.timestamp = LocalDateTime.now();
    }

    public ErrorResponse(ErrorEnum errorEnum) {
        this.timestamp = LocalDateTime.now();
        this.statusCode = errorEnum.getCode();
        this.error = errorEnum.getType();
        this.message = errorEnum.getMessage();
    }

    @Override
    public String toString() {
        return "#### ERROR. ErrorResponse{" +
                "timestamp=" + timestamp +
                ", statusCode=" + statusCode +
                ", error='" + error + '\'' +
                ", message='" + message + '\'' +
                ", path='" + path + '\'' +
                '}';
    }
}

