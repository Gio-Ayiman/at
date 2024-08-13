package pro.bakoai.apipvittransaction.mappers;

import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.entities.KYCResponse;
import pro.bakoai.apipvittransaction.http.entities.KYCMoovResponse;

@Component
public class KYCMapper {

    public KYCResponse toKYCResponse(KYCMoovResponse kycMoovResponse) {
        return KYCResponse.builder()
                .firstName(kycMoovResponse.getFirstName())
                .lastName(kycMoovResponse.getLastName())
                .phoneNumber(kycMoovResponse.getPhoneNumber())
                .isBlocked(kycMoovResponse.isBlocked())
                .country(kycMoovResponse.getCountry())
                .build();
    }
}
