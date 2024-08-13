package pro.bakoai.apipvittransaction.resources;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pro.bakoai.apipvittransaction.entities.request.ValidateRepatriationRequest;
import pro.bakoai.apipvittransaction.services.RepatriationService;

@RequiredArgsConstructor
@RequestMapping("repatriation")
@Tag(name = "Repatriation Resource")
@RestController
public class RepatriationResource {
    private final RepatriationService repatriationService;

    @PostMapping
    public ResponseEntity<Void> repatriate(@RequestBody @Valid ValidateRepatriationRequest request) {
        repatriationService.validateRepatriationRequest(request);
        return ResponseEntity.ok().build();
    }
}
