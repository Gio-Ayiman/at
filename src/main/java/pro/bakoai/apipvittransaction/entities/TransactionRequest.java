package pro.bakoai.apipvittransaction.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.hibernate.validator.constraints.Length;
import pro.bakoai.apipvittransaction.core.entities.BaseEntityIdDto;
import pro.bakoai.apipvittransaction.enums.*;

import java.time.LocalDateTime;

@Getter
@Setter
@ToString
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionRequest extends BaseEntityIdDto {
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private LocalDateTime createdDate;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String createdBy;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String updatedBy;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private TransactionStatus transStatus;


    @NotNull(message = "Please provide transaction reference")
    @Schema(description = "Transaction reference", example = "REFX120239093")
    private String transRef;

    @NotNull(message = "Please provide transaction amount")
//    @Min(value = 100, message = "Amount must be greater or equal to 100")
//    @Max(value = 500000, message = "Amount must be less to 500000")
    @Schema(description = "Transaction amount", example = "1000")
    private Double transAmount;

    @NotNull(message = "Please provide transaction msisdn")
    @Schema(description = "Transaction msisdn", example = "074****67")
    private String transMsisdn;

    @Schema(description = "Free information for transaction", example = "Toto")
    private String transFree;

    @NotNull(message = "Please provide transaction fees")
    @Schema(description = "Transaction fees", example = "0")
    private Double transFees;

    @NotNull(message = "Please provide transaction agent")
    @Schema(description = "Transaction agent", example = "AGENT-001")
    private String transAgent;

    @NotNull(message = "Please provide currency")
    @Schema(description = "Transaction currency", example = "CFA")
    private String transCurrency;

    @NotNull(message = "Please provide transaction operation")
    @Schema(description = "Transaction operation", example = "PAIEMENT")
    private TransactionOperation transOperation;

    @NotNull(message = "Please provide transaction charge")
    @Schema(description = "Who is support transaction fees", example = "MERCHANT")
    private TransactionCharge transCharge;

    @NotNull(message = "Please provide operator")
    @Schema(description = "Transaction operator", example = "AIRTEL_MONEY")
    private Operator transOperator;

    @NotNull(message = "Please provide operation account")
    @Schema(description = "Operation account", example = "OP-001XL")
    private String transAccountOperation;

//    @Length(max = 3, message = "Country must be 3 characters long")
    @NotNull(message = "Please provide transaction country")
    @Schema(description = "Transaction country", example = "GA")
    private String transCountry;

    @Schema(description = "Transaction callback url", example = "https://www.google.com")
    private Long transCallbackUrl;

    @Schema(description = "Transaction failed redirection url", example = "https://www.google.com")
    private Long transFailedRedirectionUrl;

    @Schema(description = "Transaction redirection url", example = "https://www.google.com")
    private Long transRedirectionUrl;

    @Schema(description = "Transaction success redirection url", example = "https://www.google.com")
    private TransactionType transType;


}
