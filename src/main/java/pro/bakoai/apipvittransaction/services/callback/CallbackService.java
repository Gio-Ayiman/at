package pro.bakoai.apipvittransaction.services.callback;

import pro.bakoai.apipvittransaction.entities.AbstractTransaction;
import pro.bakoai.apipvittransaction.entities.CallbackRequest;

public interface CallbackService {
    void sendCallback(AbstractTransaction transaction);

    void sendCallback(CallbackRequest request);
}
