package pro.bakoai.apipvittransaction.services;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.exceptions.EntityNotFoundException;
import pro.bakoai.apipvittransaction.entities.Test;
import pro.bakoai.apipvittransaction.repositories.TestRepository;

@Slf4j
@Service
@AllArgsConstructor
public class TestService {
    private TestRepository testRepository;

    public Test getOne(Long id) {
        log.info("### TestService.getOne({})", id);
        return testRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(Test.class));
    }

    public Test getOneByTypeTransactionId(Long id) {
        log.info("### TestService.getOneByTypeTransactionId({})", id);
        return testRepository.findByTypeTransactionId(id).orElseThrow(() -> new EntityNotFoundException(Test.class));
    }
}
