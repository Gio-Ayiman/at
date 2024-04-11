package pro.bakoai.apipvittransaction.core.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pro.bakoai.apipvittransaction.core.entities.PingRequest;
import pro.bakoai.apipvittransaction.core.entities.PingResponse;
import pro.bakoai.apipvittransaction.core.exceptions.ErrorResponse;
import pro.bakoai.apipvittransaction.core.services.PingService;

@RestController
@AllArgsConstructor
@RequestMapping("/ping")
@Tag(name = "Ping Resource")
public class PingResource {
    private PingService pingService;

    @PostMapping
    @Operation(
            operationId = "ping",
            summary = "This API is used for test connectivity with the application",
            description = "We passed a pindId and the server respond with a pongId wich is the value of pingId plus one - Last modified date = 28-03-2024"
    )
    @ApiResponse(responseCode = "200", description = "OK", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = PingResponse.class), examples = @ExampleObject(value = "{\"pongId\": 1001}")))
    @ApiResponse(responseCode = "400", description = "Bad request", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "500", description = "Internal Server Error", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)))
    @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "The ping request", required = true, content = @Content(schema = @Schema(implementation = PingRequest.class), mediaType = MediaType.APPLICATION_JSON_VALUE, examples = @ExampleObject(value =  "{\"pingId\": 1000}")))
    public ResponseEntity<PingResponse> ping(@Valid @RequestBody PingRequest pingRequest, HttpServletRequest request) {
        PingResponse pingResponse = pingService.ping(pingRequest, request.getRemoteAddr());
        return ResponseEntity.ok(pingResponse);
    }



}
