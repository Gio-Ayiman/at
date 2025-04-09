package pro.bakoai.apipvittransaction.http.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import pro.bakoai.apipvittransaction.entities.StatusResponse;
import pro.bakoai.apipvittransaction.entities.request.OrabankStatusResponse;
import pro.bakoai.apipvittransaction.entities.request.VisaApiResponse;
import pro.bakoai.apipvittransaction.http.config.ApplicationProperties;
import pro.bakoai.apipvittransaction.http.entities.TransactionVisaRequest;
import pro.bakoai.apipvittransaction.http.entities.TransactionVisaResponse;

@Service
@Slf4j
public class VisaService {
    private final RestClient restClient;

    public VisaService(RestClient.Builder restClient, ApplicationProperties properties) {
        this.restClient = restClient
                .baseUrl(properties.getVisaBasePath())
                .build();
    }

    public TransactionVisaResponse makeTransactionVisa(TransactionVisaRequest request) {
        return restClient.post()
                .uri("/transactions")
                .body(request)
                .retrieve()
                .body(TransactionVisaResponse.class);
    }

    public StatusResponse getVisaStatus(String reference) {
        return restClient.get()
                .uri("/status?ref="+reference+"&country=ga")
                .retrieve()
                .body(StatusResponse.class);

    }

    public OrabankStatusResponse getVisaStatusV2(String reference) {
        return restClient.get()
                .uri("/transactions/status?transactionId="+reference)
                .retrieve()
                .body(OrabankStatusResponse.class);
    }
}
