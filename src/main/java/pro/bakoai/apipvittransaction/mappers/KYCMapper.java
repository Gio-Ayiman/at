package pro.bakoai.apipvittransaction.mappers;

import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.KYCInternalResponse;
import pro.bakoai.apipvittransaction.entities.KycResponse;
import pro.bakoai.apipvittransaction.http.entities.KYCMoovResponse;

@Component
public class KYCMapper {

    public KYCInternalResponse toKYCResponse(KYCMoovResponse kycMoovResponse) {
        return KYCInternalResponse.builder()
                .firstName(kycMoovResponse.getFirstName())
                .lastName(kycMoovResponse.getLastName())
                .phoneNumber(kycMoovResponse.getPhoneNumber())
                .isBlocked(kycMoovResponse.isBlocked())
                .country(kycMoovResponse.getCountry())
                .build();
    }

    public KycResponse toKycResponse(KYCInternalResponse kyc) {
        return KycResponse.builder()
                .fullName(kyc.getFirstName() + " " + kyc.getLastName())
                .phoneNumber(Helper.denormalizeGabonPhoneNumber(kyc.getPhoneNumber()))
                .isActive(!kyc.getIsBlocked())
                .build();
    }

    public KycResponse toKycTestResponse(String phoneNumber) {
        return KycResponse.builder()
                .fullName("John Doe")
                .phoneNumber(Helper.denormalizeGabonPhoneNumber(phoneNumber))
                .isActive(true)
                .build();
    }
}
