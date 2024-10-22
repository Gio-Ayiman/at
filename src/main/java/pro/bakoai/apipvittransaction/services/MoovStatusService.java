package pro.bakoai.apipvittransaction.services;

import pro.bakoai.apipvittransaction.entities.StatusResponse;

public interface MoovStatusService {
    StatusResponse getOperatorStatus(String transactionID);
}
