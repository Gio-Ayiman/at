package pro.bakoai.apipvittransaction.http.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.IOUtils;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import pro.bakoai.apipvittransaction.core.exceptions.ErrorResponse;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.entities.KYCResponse;
import pro.bakoai.apipvittransaction.entities.request.CollectionAirtelRequest;
import pro.bakoai.apipvittransaction.entities.request.DisbursementAirtelRequest;
import pro.bakoai.apipvittransaction.entities.request.TransactionAirtelResponse;
import pro.bakoai.apipvittransaction.http.config.AirtelConfiguration;
import pro.bakoai.apipvittransaction.http.entities.CollectionResponse;
import pro.bakoai.apipvittransaction.http.entities.DisbursementResponse;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Service
@Slf4j
public class AirtelService {
    private final RestClient restClient;
    private final ObjectMapper objectMapper;

    public AirtelService(RestClient.Builder restClient, AirtelConfiguration properties, ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
        this.restClient = restClient
                .baseUrl(properties.getUrl())
                .build();
    }


    public CollectionResponse collection(CollectionAirtelRequest body, String xCountry, String xCurrency) {
        return  restClient.post()
                .uri("/collection")
                .header("X-Country", xCountry)
                .header("X-Currency", xCurrency)
                .body(body)
                .retrieve()
                .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(), (request, response) -> {
                    throwRightError(response);
                })
                .body(CollectionResponse.class);
    }


    public DisbursementResponse disbursement(DisbursementAirtelRequest body, String xCountry, String xCurrency) {
        return  restClient.post()
                .uri("/disbursements/payments")
                .header("X-Country", xCountry)
                .header("X-Currency", xCurrency)
                .body(body)
                .retrieve()
                .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(), (request, response) -> {
                    throwRightError(response);
                })
                .body(DisbursementResponse.class);
    }

    public KYCResponse kyc(String phoneNumber, String xCountry, String xCurrency) {
        return  restClient.get()
                .uri("/account/kyc/{phoneNumber}", phoneNumber)
                .header("X-Country", xCountry)
                .header("X-Currency", xCurrency)
                .retrieve()
                .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(), (request, response) -> {
                    throwRightError(response);
                })
                .body(KYCResponse.class);
    }

    private void throwRightError(ClientHttpResponse response) {
        try {
            String body = IOUtils.toString(response.getBody(), StandardCharsets.UTF_8);
            log.info("Error => {} ", body);
            ErrorResponse errorResponse = objectMapper.readValue(body, ErrorResponse.class);
            throw new UnprocessableOperationException(errorResponse);
        } catch (IOException exception) {
            log.error("Error while parsing response body", exception);
            throw new UnprocessableOperationException(ErrorEnum.INTERNAL_SERVER_ERROR);
        }
    }
}
