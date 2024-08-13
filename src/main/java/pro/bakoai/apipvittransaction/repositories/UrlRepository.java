package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pro.bakoai.apipvittransaction.entities.Url;

import java.util.Optional;

public interface UrlRepository extends JpaRepository<Url, Long> {
    Optional<Url> findByMerchantAccountId(Long id);
    Optional<Url> findByCodeAndMerchantAccountId(String code, Long id);

    Optional<Url> findByCode(String code);
}
