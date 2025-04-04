package pro.bakoai.apipvittransaction.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.entities.SystemAccountCategory;
import pro.bakoai.apipvittransaction.repositories.SystemAccountCategoryRepository;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class SystemAccountCategoryService {
    private final SystemAccountCategoryRepository systemAccountCategoryRepository;


    public Optional<SystemAccountCategory> getSystemAccountCategoryByName(String name) {
        log.info("getSystemAccountCategoryByName called: {}", name);

        return systemAccountCategoryRepository.findByName(name);
    }
}
