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

        /*Set<Merchant> activeMerchants = new HashSet<>();
        activeMerchants.addAll(merchantRepository.findMerchantsWithRecentTransactionEvent(limitDate));
        activeMerchants.addAll(merchantRepository.findMerchantsWithRecentTransaction(limitDate));
        activeMerchants.addAll(merchantRepository.findMerchantsWithRecentTransactionHistory(limitDate));

        List<Long> activeMerchantIds = activeMerchants.stream()
                .map(Merchant::getId)
                .toList();

        merchantRepository.deactivateMerchantsNotIn(activeMerchantIds);*/
        merchantRepository.deactivateMerchantsNotActiveSince(limitDate);
    }


}
