package pro.bakoai.apipvittransaction.resources;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pro.bakoai.apipvittransaction.entities.KYCInternalResponse;
import pro.bakoai.apipvittransaction.services.KYCService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/kyc")
@Tag(name = "KYC Resource")
public class KYCResource {
    private final KYCService kycService;

    @GetMapping("/{phoneNumber}")
    @Operation(
            operationId = "getKYC",
            summary = "Get KYC of account",
            description = "This API is used for get KYC of phone number",
            parameters = {
                    @Parameter(name = "phoneNumber", description = "Phone number of kyc to be obtained", required = true, schema = @Schema(type = "string"), in = io.swagger.v3.oas.annotations.enums.ParameterIn.PATH),
                    @Parameter(name = "X-Country", description = "Country code of transaction", required = true, schema = @Schema(type = "string"), in = io.swagger.v3.oas.annotations.enums.ParameterIn.HEADER, example = "GA"),
                    @Parameter(name = "X-Currency", description = "Currency code of transaction", required = true, schema = @Schema(type = "string"), in = io.swagger.v3.oas.annotations.enums.ParameterIn.HEADER, example = "CFA")
            }
    )
    @ApiResponse(responseCode = "200", description = "OK", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = KYCInternalResponse.class)))
    @ApiResponse(responseCode = "400", description = "Bad request", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = KYCInternalResponse.class)))
    @ApiResponse(responseCode = "500", description = "Internal Server Error", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = KYCInternalResponse.class)))
    public ResponseEntity<KYCInternalResponse> getKYC(@PathVariable String phoneNumber, @RequestHeader("X-Country") String xCountry, @RequestHeader("X-Currency") String xCurrency) {
        KYCInternalResponse response = kycService.getAirtelKyc(phoneNumber, xCountry, xCurrency);
        return ResponseEntity.ok(response);
    }
}
