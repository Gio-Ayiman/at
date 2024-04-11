package pro.bakoai.apipvittransaction.core.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.entities.PingRequest;
import pro.bakoai.apipvittransaction.core.entities.PingResponse;
import pro.bakoai.apipvittransaction.core.utils.FileHelper;

@Service
@AllArgsConstructor
public class PingService {
    private FileHelper fileHelper;

    public PingResponse ping(PingRequest pingRequest, String ipAddress) {

        return PingResponse.builder()
                .pongId(pingRequest.getPingId() + 1)
                .build();
    }
}
