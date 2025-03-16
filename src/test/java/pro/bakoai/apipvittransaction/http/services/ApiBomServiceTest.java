package pro.bakoai.apipvittransaction.http.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.client.RestClient;
import pro.bakoai.apipvittransaction.entities.dtos.NotificationDto;
import pro.bakoai.apipvittransaction.http.config.ApplicationProperties;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class ApiBomServiceTest {

    /*private ApiBomService service;
    private MockWebServer server;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setUp() throws IOException {
        server = new MockWebServer();
        server.start();

        RestClient.Builder restClient = RestClient.builder();

        ApplicationProperties properties = new ApplicationProperties();
        properties.setBomBasePath(server.url("/").toString());

//        service = new ApiBomService(restClient, properties);
    }

    @AfterEach
    void tearDown() throws IOException {
        server.shutdown();
    }

    @Test
    void testNotify_success() throws Exception {
        server.enqueue(new MockResponse().setResponseCode(200));

        NotificationDto notificationDto = NotificationDto.builder()
                .title("title")
                .message("message")
                .build();

        service.notify(notificationDto);

        var request = server.takeRequest();
        assertEquals("POST", request.getMethod());
        assertEquals("/api/bom/v1/notify", request.getPath());


        String requestBody = request.getBody().readUtf8();
        NotificationDto sentNotification = objectMapper.readValue(requestBody, NotificationDto.class);
        assertEquals("title", sentNotification.getTitle());
        assertEquals("message", sentNotification.getMessage());

    }*/

}