package pro.bakoai.apipvittransaction.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.entities.Callback;
import pro.bakoai.apipvittransaction.repositories.CallbackRepository;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class CallbackService {
    private final CallbackRepository callbackRepository;

    public void save(Callback callback) {
        log.info("### CallbackService.save({})", callback);
        callbackRepository.save(callback);
    }
}
