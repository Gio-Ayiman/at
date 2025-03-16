package pro.bakoai.apipvittransaction.services.callback;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.entities.AbstractTransaction;
import pro.bakoai.apipvittransaction.entities.CallbackRequest;
import pro.bakoai.apipvittransaction.entities.CallbackResponse;
import pro.bakoai.apipvittransaction.event.CallbackResponseEvent;
import pro.bakoai.apipvittransaction.http.services.ApiMerchantService;
import pro.bakoai.apipvittransaction.mappers.CallbackMapper;

@Slf4j
@Service
@RequiredArgsConstructor
public class CallbackServiceImpl implements CallbackService {
    private final CallbackMapper callbackMapper;
    private final ApiMerchantService apiMerchantService;
    private final ApplicationEventPublisher publisher;

    @Override
    public void sendCallback(AbstractTransaction transaction) {
        log.info("### CallbackServiceImpl.sendCallBack({})", transaction.getTransactionId());

        String callbackMediaType = transaction.getCallbackContentType() == null ? MediaType.APPLICATION_JSON_VALUE : transaction.getCallbackContentType();
        CallbackRequest request = callbackMapper.toCallBackRequest(transaction, callbackMediaType);

        CallbackResponse response = apiMerchantService.sendCallback(request);
        publisher.publishEvent(new CallbackResponseEvent(this, response));
    }

    @Override
    public void sendCallback(CallbackRequest request) {
        log.info("### CallbackServiceImpl.sendCallBack({})", request.getTransactionId());

        CallbackResponse response = apiMerchantService.sendCallback(request);
        publisher.publishEvent(new CallbackResponseEvent(this, response));
    }
}
