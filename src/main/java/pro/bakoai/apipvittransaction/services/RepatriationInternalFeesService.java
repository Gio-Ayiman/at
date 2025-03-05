package pro.bakoai.apipvittransaction.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.entities.RepatriationInternalFees;
import pro.bakoai.apipvittransaction.mappers.RepatriationInternalFeesMapper;
import pro.bakoai.apipvittransaction.repositories.RepatriationInternalFeesRepository;
import pro.bakoai.apipvittransaction.services.fees.airtel.CommissionCreated;

@Slf4j
@Service
@RequiredArgsConstructor
public class RepatriationInternalFeesService {
    private final RepatriationInternalFeesRepository repatriationInternalFeesRepository;
    private final RepatriationInternalFeesMapper repatriationInternalFeesMapper;


    @Transactional
    public RepatriationInternalFees save(CommissionCreated commissionCreated) {
        log.info("Saving commission internal fees with reference {}", commissionCreated.getCommissionReference());
        log.debug("Saving commission internal fees {}", commissionCreated);

        RepatriationInternalFees repatriationInternalFees = repatriationInternalFeesMapper.toRepatriationInternalFees(commissionCreated);

        return repatriationInternalFeesRepository.save(repatriationInternalFees);
    }
}
