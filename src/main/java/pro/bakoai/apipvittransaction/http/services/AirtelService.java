package pro.bakoai.apipvittransaction.http.services;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import pro.bakoai.apipvittransaction.core.exceptions.HttpException;
import pro.bakoai.apipvittransaction.entities.KYCResponse;
import pro.bakoai.apipvittransaction.entities.Transaction;
import pro.bakoai.apipvittransaction.entities.request.CollectionAirtelRequest;
import pro.bakoai.apipvittransaction.entities.request.DisbursementAirtelRequest;
import pro.bakoai.apipvittransaction.entities.request.TransactionAirtelResponse;
import pro.bakoai.apipvittransaction.http.config.AirtelConfiguration;

@Service
@Slf4j
public class AirtelService {
    private final RestClient restClient;

    public AirtelService(RestClient.Builder restClient, AirtelConfiguration properties) {
        this.restClient = restClient
                .baseUrl(properties.getUrl())
                .build();
    }


    public TransactionAirtelResponse collection(CollectionAirtelRequest body, String xCountry, String xCurrency) {
        return  restClient.post()
                .uri("/collection")
                .header("X-Country", xCountry)
                .header("X-Currency", xCurrency)
                .body(body)
                .retrieve()
                .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(), (request, response) -> {
                    throw new HttpException(500, "", "", null);
                })
                .body(TransactionAirtelResponse.class);
    }


    public TransactionAirtelResponse disbursement(DisbursementAirtelRequest body, String xCountry, String xCurrency) {
        return  restClient.post()
                .uri("/disbursement/payment")
                .header("X-Country", xCountry)
                .header("X-Currency", xCurrency)
                .body(body)
                .retrieve()
                .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(), (request, response) -> {
                    throw new HttpException(500, "", "", null);
                })
                .body(TransactionAirtelResponse.class);
    }

    public KYCResponse kyc(String phoneNumber, String xCountry, String xCurrency) {
        return  restClient.get()
                .uri("/account/kyc/{phoneNumber}", phoneNumber)
                .header("X-Country", xCountry)
                .header("X-Currency", xCurrency)
                .retrieve()
                .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(), (request, response) -> {
                    throw new HttpException(500, "", "", null);
                })
                .body(KYCResponse.class);
    }
}
