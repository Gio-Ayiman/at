package pro.bakoai.apipvittransaction.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.entities.*;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
import pro.bakoai.apipvittransaction.http.services.ApiMerchantService;
import pro.bakoai.apipvittransaction.mappers.CallbackMapper;
import pro.bakoai.apipvittransaction.repositories.CallbackRepository;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class CallbackService {
    private final CallbackRepository callbackRepository;
    private final CallbackMapper callbackMapper;
    private final ApiMerchantService apiMerchantService;
    private final UrlService urlService;
    private final RepatriationService repatriationService;

    public void save(Callback callback) {
        log.info("### CallbackService.save({})", callback);
        callbackRepository.save(callback);
    }

    public void sendCallBack(AbstractTransaction transaction, Long merchantAccountId, String operatorReferenceId) {
        log.info("### CallbackService.sendCallBack({}, {}, {})", transaction, merchantAccountId, operatorReferenceId);

        String url = urlService.getUrlValue(transaction.getCallbackUrl(), merchantAccountId);
        String callbackMediaType = transaction.getCallbackContentType() == null ? MediaType.APPLICATION_JSON_VALUE : transaction.getCallbackContentType();

        CallbackRequest request = callbackMapper.toCallBackRequest(operatorReferenceId, transaction, callbackMediaType, url);

        if (transaction.getStatus().equals(TransactionStatus.SUCCESS) && transaction.getOperation().equals(TransactionOperation.PAYMENT))
            repatriationService.autoRepatriation(transaction.getOperationAccount(), transaction.getAmount(), transaction.getTransactionId());

        apiMerchantService.sendCallback(request);
    }

    public CallbackResponse sendTestCallback(AbstractTransaction transaction, Long merchantAccountId) {
        log.info("### CallbackService.sendTestCallback({})", transaction);

        String url = urlService.getUrlValue(transaction.getCallbackUrl(), merchantAccountId);
        int code = 0;

        if (transaction instanceof TransactionTest) {
            code = ((TransactionTest) transaction).getResponseCode();
        }

        String callbackMediaType = transaction.getCallbackContentType() == null ? MediaType.APPLICATION_JSON_VALUE : transaction.getCallbackContentType();
        log.info("CallbackMediaType: {}", callbackMediaType);

        return apiMerchantService.sendCallback(callbackMapper.toCallbackRequest(transaction, code, url, callbackMediaType));
    }


}
