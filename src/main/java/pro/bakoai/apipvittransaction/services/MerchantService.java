package pro.bakoai.apipvittransaction.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.entities.Merchant;
import pro.bakoai.apipvittransaction.repositories.MerchantRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class MerchantService {
    private final MerchantRepository merchantRepository;


    @Transactional
    public void deactivateInactiveMerchants() {
        LocalDateTime limitDate = LocalDateTime.now().minusMonths(3);
        merchantRepository.deactivateMerchantsNotActiveSince(limitDate);
    }

    public void alertInactiveMerchants() {
        LocalDateTime limitDate = LocalDateTime.now().minusMonths(3);
        List<Merchant> merchants = merchantRepository.findInactiveMerchantsSince(limitDate);

        merchants.forEach(merchant -> {
            // TODO implement sent email alert
        });
    }


}
