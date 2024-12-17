package pro.bakoai.apipvittransaction.resources;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pro.bakoai.apipvittransaction.entities.AccountBalanceResponse;
import pro.bakoai.apipvittransaction.services.AccountOperationService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/operation-accounts")
@Tag(name = "Operation Account Resource")
public class AccountResource {
    private final AccountOperationService accountOperationService;

    @GetMapping("/{code}/balance")
    public ResponseEntity<AccountBalanceResponse> getBalance(@PathVariable String code) {
        AccountBalanceResponse response = accountOperationService.checkBalance(code);
        return ResponseEntity.ok(response);
    }


}
