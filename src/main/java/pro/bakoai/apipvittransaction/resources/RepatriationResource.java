package pro.bakoai.apipvittransaction.resources;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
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

    @GetMapping("/fees")
    public ResponseEntity<Double> getFees(@RequestParam Long repatriationAccountTypeId, @RequestParam Double amount) {
        Double fees = repatriationService.getFees(repatriationAccountTypeId, amount);
        return ResponseEntity.ok(fees);
    }

    @GetMapping("/cron-recall-repatriation")
    public void recall() {
        repatriationService.recallRepatriation();
    }
}
