package pro.bakoai.apipvittransaction.http.services;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.IOUtils;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;
import pro.bakoai.apipvittransaction.entities.MerchantInternalBalance;
import pro.bakoai.apipvittransaction.entities.StatusResponse;
import pro.bakoai.apipvittransaction.http.config.MoovConfigurationProperties;
import pro.bakoai.apipvittransaction.http.entities.KYCMoovResponse;
import pro.bakoai.apipvittransaction.http.entities.request.TransactionMoovRequest;
import pro.bakoai.apipvittransaction.http.entities.response.TransactionMoovResponse;

import java.nio.charset.StandardCharsets;

@Service
@Slf4j
public class MoovService {
    private final RestClient restClient;

    public MoovService(RestClient.Builder restClient, MoovConfigurationProperties moovConfig) {
        this.restClient = restClient
                .baseUrl(moovConfig.getUrl())
                .build();
    }

    public KYCMoovResponse getKyc(String phoneNumber, String requestReference) {

        return restClient.get()
                .uri("/accounts/kyc?clientNumber={phoneNumber}&requestReference={requestReference}", phoneNumber, requestReference)
                .retrieve()
                .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(), (request, response) -> {
                    // TODO Implement error handling
                    log.error("Error == RestCLientKYC ");
                    String resp = IOUtils.toString(response.getBody(), StandardCharsets.UTF_8);
                    log.info("Error => {} ", resp);
                })
                .body(KYCMoovResponse.class);
    }

    public TransactionMoovResponse createTransaction(TransactionMoovRequest transaction) {
        log.info("Request Transaction => {} ", transaction);

        return restClient.post()
                .uri("/transactions")
                .body(transaction)
                .retrieve()
                .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(), (request, response) -> {
                    // TODO Implement error handling
                    log.error("Error == Transaction ");
                    String body = IOUtils.toString(response.getBody(), StandardCharsets.UTF_8);
                    log.info("Error => {} ", body);
                })
                .body(TransactionMoovResponse.class);
    }

    public StatusResponse getStatus(String transactionId, String originatorTransactionID) {
        log.info("Request moov status {}", transactionId);

        return restClient.get()
                .uri("/transactions/status?transactionID={transactionId}&originatorConversationID={originatorTransactionId}", transactionId, originatorTransactionID)
                .retrieve()
                .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(), (request, response) -> {
                    // TODO Implement error handling
                    log.error("Error == GetStatus ");
                    String resp = IOUtils.toString(response.getBody(), StandardCharsets.UTF_8);
                    log.info("Error => {} ", resp);
                })
                .body(StatusResponse.class);
    }

    public MerchantInternalBalance getMerchantBalance(String phoneNumber, String reference) {
        return restClient.get()
                .uri("/accounts/merchants/balance?transactionId={reference}&merchantAccountNumber={phoneNumber}", reference, phoneNumber)
                .retrieve()
                .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(), (request, response) -> {
                    log.error("Error == GetBalance ");
                    String resp = IOUtils.toString(response.getBody(), StandardCharsets.UTF_8);
                    log.info("Error => {} ", resp);
                })
                .body(MerchantInternalBalance.class);
    }

    public MerchantInternalBalance getMerchantBalance(String reference) {
        return restClient.get()
                .uri("/accounts/balance?transactionId={reference}", reference)
                .retrieve()
                .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(), (request, response) -> {
                    log.error("Error == GetBalance ");
                    String resp = IOUtils.toString(response.getBody(), StandardCharsets.UTF_8);
                    log.info("Error => {} ", resp);
                })
                .body(MerchantInternalBalance.class);
    }
}
