package pro.bakoai.apipvittransaction.resources;

import io.swagger.v3.oas.annotations.Hidden;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pro.bakoai.apipvittransaction.entities.AccountBalanceResponse;
import pro.bakoai.apipvittransaction.services.MerchantBalanceService;

@RestController
@RequiredArgsConstructor
@Hidden
public class BalanceResource {
    private final MerchantBalanceService merchantBalanceService;

    @GetMapping("/merchants/balance")
    public ResponseEntity<AccountBalanceResponse> getMerchantBalance(@RequestParam("merchantPhoneNumber") String merchantPhoneNumber) {
        AccountBalanceResponse accountBalanceResponse = merchantBalanceService.getBalance(merchantPhoneNumber);

        return ResponseEntity.ok(accountBalanceResponse);
    }

    @GetMapping("/airtel/balance")
    public ResponseEntity<AirtelAccountBalanceResponse> getAirtelBalance() {
        AirtelAccountBalanceResponse balance = merchantBalanceService.getAirtelBalance();
        return ResponseEntity.ok(balance);
    }

    @GetMapping("/moov/balance")
    public ResponseEntity<AccountBalanceResponse> getMoovBalance() {
        AccountBalanceResponse balance = merchantBalanceService.getMoovBalance();
        return ResponseEntity.ok(balance);
    }
}
