package pro.bakoai.apipvittransaction.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.entities.Url;
import pro.bakoai.apipvittransaction.repositories.UrlRepository;

import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class UrlService {
    private final UrlRepository urlRepository;
    public String getUrlValue(String code, Long merchantAccountId) {
        log.info("### UrlService.getUrlValue({}, {})", code, merchantAccountId);

        Optional<Url> url = urlRepository.findByCodeAndMerchantAccountId(code, merchantAccountId);
        return checkActiveUrl(url);
    }

    public String getUrlValue(String code) {
        log.info("### UrlService.getUrlValue({})", code);

        Optional<Url> url = urlRepository.findByCode(code);
        return checkActiveUrl(url);
    }

    private String checkActiveUrl(Optional<Url> url) {
        if (url.isPresent()) {
            if (!url.get().isActive()) {
                throw new UnprocessableOperationException(ErrorEnum.URL_NOT_ACTIVE, url.get().getCode());
            }

            return url.get().getValue();
        }

        throw new UnprocessableOperationException(ErrorEnum.ENTITY_NOT_FOUND, Url.class.getSimpleName());
    }
}
