package pro.bakoai.apipvittransaction.http.services;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.IOUtils;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import pro.bakoai.apipvittransaction.entities.CallbackRequest;
import pro.bakoai.apipvittransaction.entities.CallbackResponse;
import pro.bakoai.apipvittransaction.http.config.ApiMerchantConfigurationProperties;
import pro.bakoai.apipvittransaction.http.interceptors.RequestInterceptor;

import java.nio.charset.StandardCharsets;

@Service
@Slf4j
public class ApiMerchantService {
    private final RestClient restClient;
    private final ApiMerchantConfigurationProperties properties;

    public ApiMerchantService(RestClient.Builder restClient, ApiMerchantConfigurationProperties properties, RequestInterceptor requestInterceptor) {
        this.properties = properties;
        this.restClient = restClient
                .baseUrl(properties.getUrl())
                .requestInterceptor(requestInterceptor)
                .build();
    }

    public CallbackResponse sendCallback(CallbackRequest request) {
        log.info("Request Callback => {} ", request);

        return restClient.post()
                .uri(properties.getUrl() + properties.getCallbackPath())
                .body(request)
                .retrieve()
                .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(), (request1, response) -> {
                    log.info("Error Callback => {} ", response);
                    String resp = IOUtils.toString(response.getBody(), StandardCharsets.UTF_8);
                    log.info("Error => {} ", resp);
                })
                .body(CallbackResponse.class);
    }
}
    