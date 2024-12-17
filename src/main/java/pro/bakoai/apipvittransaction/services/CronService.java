package pro.bakoai.apipvittransaction.services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.enums.SequenceName;

@Slf4j
@Service
public class CronService {

    @PersistenceContext
    private EntityManager entityManager;

    public void resetSequences() {
        log.info("### CronService.resetSequences() ####");

        for (SequenceName sequenceName : SequenceName.values()) {
            Helper.resetSequence(entityManager, sequenceName.getValue(), 0L);
        }
    }
}
