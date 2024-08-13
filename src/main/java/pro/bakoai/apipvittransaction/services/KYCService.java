package pro.bakoai.apipvittransaction.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.exceptions.NullEntityException;
import pro.bakoai.apipvittransaction.entities.KYCResponse;
import pro.bakoai.apipvittransaction.http.entities.KYCMoovResponse;
import pro.bakoai.apipvittransaction.http.services.AirtelService;
import pro.bakoai.apipvittransaction.http.services.MoovService;
import pro.bakoai.apipvittransaction.mappers.KYCMapper;

@Service
@Slf4j
@RequiredArgsConstructor
public class KYCService {
    private final AirtelService airtelService;
    private final MoovService moovService;
    private final KYCMapper kycMapper;

    public KYCResponse getAirtelKyc(String msisdn, String country, String currency) {
        log.info("### KYCService.getAirtelKyc({}, {}, {})", msisdn, country, currency);

        if (msisdn == null || country == null || currency == null) {
            log.error("### ERROR. TransactionService.getKYC: msisdn, country or currency is null");
            throw new NullEntityException(String.class);
        }

        return airtelService.kyc(msisdn, country, currency);
    }


    public KYCResponse getMoovKyc(String customerPhoneNumber, String requestReference) {
        log.info("### KYCService.getMoovKyc({}, {})", customerPhoneNumber, requestReference);

        if (customerPhoneNumber == null || requestReference == null) {
            log.error("### ERROR. TransactionService.getKYC: customerPhoneNumber or requestReference is null");
            throw new NullEntityException(String.class);
        }

        KYCMoovResponse response = moovService.getKyc(customerPhoneNumber, requestReference);

        return kycMapper.toKYCResponse(response);
    }
}
