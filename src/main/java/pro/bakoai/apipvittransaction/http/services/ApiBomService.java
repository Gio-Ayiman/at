package pro.bakoai.apipvittransaction.http.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import pro.bakoai.apipvittransaction.entities.dtos.NotificationDto;
import pro.bakoai.apipvittransaction.http.config.ApplicationProperties;

@Slf4j
@Service
public class ApiBomService {
    private final RestClient restClient;

    public ApiBomService(RestClient.Builder restClient, ApplicationProperties applicationProperties) {
        this.restClient = restClient
                .baseUrl(applicationProperties.getBomBasePath())
                .build();
    }


    public void notify(NotificationDto notification) {
        log.info("### ApiBomService.notify({})", notification.getTitle());

        restClient.post()
                .uri("/api/bom/v1/notify")
                .body(notification)
                .retrieve();
    }
}
