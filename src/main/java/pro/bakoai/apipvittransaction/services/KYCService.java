package pro.bakoai.apipvittransaction.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.exceptions.NullEntityException;
import pro.bakoai.apipvittransaction.entities.KYCResponse;
import pro.bakoai.apipvittransaction.http.services.AirtelService;

@Service
@Slf4j
@RequiredArgsConstructor
public class KYCService {
    private final AirtelService airtelService;

    public KYCResponse getKYC(String msisdn, String country, String currency) {
        log.info("### TransactionService.getKYC({}, {}, {})", msisdn, country, currency);

        if (msisdn == null || country == null || currency == null) {
            log.error("### ERROR. TransactionService.getKYC: msisdn, country or currency is null");
            throw new NullEntityException(String.class);
        }

        return airtelService.kyc(msisdn, country, currency);
    }
}
