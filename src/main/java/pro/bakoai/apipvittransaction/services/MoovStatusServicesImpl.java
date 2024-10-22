package pro.bakoai.apipvittransaction.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.StatusResponse;
import pro.bakoai.apipvittransaction.http.services.MoovService;
import pro.bakoai.apipvittransaction.repositories.TransactionRepository;

@Service
@Slf4j
@RequiredArgsConstructor
public class MoovStatusServicesImpl implements MoovStatusService {

    private final MoovService moovService;
    private final TransactionRepository transactionRepository;

    @Override
    public StatusResponse getOperatorStatus(String transactionID) {
        log.info("### MoovStatusServicesImpl.getOperatorStatus({})", transactionID);

        Long nextVal = transactionRepository.findNextTransactionRefSeq();
        String reference = Helper.generateRef(nextVal);

        return moovService.getStatus(transactionID, reference);
    }
}
