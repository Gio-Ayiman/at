package pro.bakoai.apipvittransaction.mappers;

import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.entities.RepatriationRequest;
import pro.bakoai.apipvittransaction.entities.RepatriationTransaction;
import pro.bakoai.apipvittransaction.enums.RepatriationMode;

import java.time.LocalDateTime;

@Component
public class RepatriationMapper {

    public RepatriationTransaction toRepatriationTransaction(Long repatriationRequestId, String status, String repatriationRequestReference, RepatriationMode repatriationMode) {
        return RepatriationTransaction.builder()
                .transactionDate(LocalDateTime.now())
                .repatriationRequestId(repatriationRequestId)
                .repatriationRequestReference(repatriationRequestReference)
                .repatriationMode(repatriationMode)
                .status(status)
                .evidence(null)
                .build();
    }
}
