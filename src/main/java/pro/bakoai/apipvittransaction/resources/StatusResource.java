package pro.bakoai.apipvittransaction.resources;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pro.bakoai.apipvittransaction.entities.StatusResponse;
import pro.bakoai.apipvittransaction.services.MoovStatusServicesImpl;

@RestController
@RequiredArgsConstructor
@RequestMapping("/status/operator")
public class StatusResource {
    private final MoovStatusServicesImpl moovStatusService;

    @GetMapping
    public ResponseEntity<StatusResponse> getStatus(@RequestParam String transId) {
        StatusResponse statusResponse = moovStatusService.getOperatorStatus(transId);

        return ResponseEntity.ok(statusResponse);
    }
}
