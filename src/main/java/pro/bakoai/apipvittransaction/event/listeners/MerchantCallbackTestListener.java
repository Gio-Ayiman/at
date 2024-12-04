package pro.bakoai.apipvittransaction.event.listeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.CallbackResponse;
import pro.bakoai.apipvittransaction.event.MerchantCallbackTestEvent;
import pro.bakoai.apipvittransaction.services.CallbackService;
import pro.bakoai.apipvittransaction.services.TransactionTestServiceV2;

import java.util.concurrent.CompletableFuture;

@Slf4j
@Component
@RequiredArgsConstructor
public class MerchantCallbackTestListener {
    private final CallbackService callbackService;
    private final TransactionTestServiceV2 transactionTestService;

    @EventListener
    public void onMerchantCallbackTestEvent(MerchantCallbackTestEvent event) {
        CompletableFuture<CallbackResponse> callbackFuture = callbackService.sendTestCallbackV2(event.getTransactionTest());

        callbackFuture.thenAccept(callbackResponse -> {
            log.info("Callback response received for transaction: {}", event.getTransactionTest().getTransactionId());

            String sms = Helper.getTransactionTestMessage(event.getTransactionTest(), event.getTransactionTest().getAccountOperation());
            int responseCode = callbackResponse == null ? 0 : callbackResponse.getResponseCode();

            transactionTestService.updateSmsAndMerchantResponseCode(
                    event.getTransactionTest().getId(),
                    sms,
                    responseCode
            );
        }).exceptionally(ex -> {
            log.error("Error processing callback for transaction: {}", event.getTransactionTest().getTransactionId(), ex);
            return null;
        });
    }
}
