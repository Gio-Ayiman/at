package pro.bakoai.apipvittransaction.resources;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pro.bakoai.apipvittransaction.core.utils.Const;
import pro.bakoai.apipvittransaction.entities.CallbackResponse;
import pro.bakoai.apipvittransaction.entities.CallbackObject;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
import pro.bakoai.apipvittransaction.services.CallbackHandlerService;
import pro.bakoai.apipvittransaction.services.TransactionService;

@RequestMapping("/callback")
@RequiredArgsConstructor
@RestController
@Tag(name = "Callback Resource")
@Slf4j
public class CallbackResource {
    private final TransactionService transactionService;
    private final CallbackHandlerService callbackHandlerService;

    @PostMapping
    public void receiveCallback(@RequestBody CallbackObject callback) {
        log.info("#### CallbackResource.receiveCallback({}, {}", callback.getStatus(), callback.getRealReferenceId());
//        transactionService.updateTransactionV2(callback.getReferenceId(), TransactionStatus.valueOf(callback.getStatus()), Const.CALLBACK, callback.getReferenceId());
        callbackHandlerService.handleOperatorCallback(callback.getReferenceId(), TransactionStatus.valueOf(callback.getStatus()), callback.getSms());
    }



    @PostMapping("/response")
    public void responseCallback(@RequestBody CallbackResponse callbackResponse) {
        transactionService.updateMerchantCallbackResponse(callbackResponse);
    }
}
