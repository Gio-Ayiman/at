package pro.bakoai.apipvittransaction.resources;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pro.bakoai.apipvittransaction.http.entities.PvitCaisseLogin;
import pro.bakoai.apipvittransaction.services.PvitCaisseService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/pvit-caisse")
@Slf4j
public class PvitCaisseResource {

    private final PvitCaisseService pvitCaisseService;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody PvitCaisseLogin login) throws JsonProcessingException {
        String response = pvitCaisseService.login(login);

        return ResponseEntity.ok()
                .header("Content-Type", MediaType.APPLICATION_JSON_VALUE)
                .body(response);
    }
}
