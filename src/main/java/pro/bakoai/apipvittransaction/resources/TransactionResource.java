package pro.bakoai.apipvittransaction.resources;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pro.bakoai.apipvittransaction.core.exceptions.ErrorResponse;
import pro.bakoai.apipvittransaction.entities.TransactionRequest;
import pro.bakoai.apipvittransaction.entities.TransactionInstantResponse;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
import pro.bakoai.apipvittransaction.services.TransactionService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/transactions")
@Tag(name = "Transaction Resource")
public class TransactionResource {
    private final TransactionService transactionService;

    @PostMapping
    @Operation(
            operationId = "transaction",
            summary = "Make transaction",
            description = "This API is used for make transaction - Last modified date = 28-03-2024",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Transaction request",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = TransactionRequest.class)
                    )
            )
    )
    @ApiResponse(
            responseCode = "200",
            description = "Transaction response",
            content = @Content(
                    schema = @Schema(implementation = TransactionInstantResponse.class),
                    mediaType = MediaType.APPLICATION_JSON_VALUE
            )
    )
    @ApiResponse(
            responseCode = "400",
            description = "Bad request",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @ApiResponse(
            responseCode = "500",
            description = "Internal Server Error",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )

    public ResponseEntity<TransactionInstantResponse> transaction(@Valid @RequestBody TransactionRequest request) {
        TransactionInstantResponse response = transactionService.makeTransaction(request);
        return ResponseEntity.ok(response);
    }

    @PutMapping()
    @Operation(
            operationId = "updateTransactionStatus",
            summary = "Update transaction status",
            description = "This API is used for update transaction status - Last modified date = 28-03-2024",
            parameters = {
                    @Parameter(
                            name = "referenceId",
                            description = "Reference ID of the transaction",
                            required = true,
                            schema = @Schema(type = "string"),
                            in = ParameterIn.QUERY
                    ),
                    @Parameter(
                            name = "status",
                            description = "Transaction status",
                            required = true,
                            schema = @Schema(type = "string"),
                            in = ParameterIn.QUERY
                    )
            }

    )
    @ApiResponse(
            responseCode = "200",
            description = "Transaction status updated",
            content = @Content(
                    schema = @Schema(implementation = Boolean.class),
                    mediaType = MediaType.APPLICATION_JSON_VALUE
            )
    )
    @ApiResponse(
            responseCode = "400",
            description = "Bad request",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @ApiResponse(
            responseCode = "500",
            description = "Internal Server Error",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    public ResponseEntity<Boolean> updateTransactionStatus(@RequestParam String referenceId, @RequestParam TransactionStatus status) {
        Boolean response = transactionService.updateTransactionStatus(referenceId, status);
        return ResponseEntity.ok(response);
    }
}
