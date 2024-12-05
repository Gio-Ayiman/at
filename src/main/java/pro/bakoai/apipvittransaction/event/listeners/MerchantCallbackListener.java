package pro.bakoai.apipvittransaction.event.listeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.entities.CallbackResponse;
import pro.bakoai.apipvittransaction.entities.Transaction;
import pro.bakoai.apipvittransaction.entities.TransactionFinal;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
import pro.bakoai.apipvittransaction.event.MerchantCallbackEvent;
import pro.bakoai.apipvittransaction.repositories.TransactionFinalRepository;
import pro.bakoai.apipvittransaction.repositories.TransactionRepository;
import pro.bakoai.apipvittransaction.services.CallbackService;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@Slf4j
@Component
@RequiredArgsConstructor
public class MerchantCallbackListener {
    private final CallbackService callbackService;
    private final TransactionFinalRepository transactionFinalRepository;
    private final TransactionRepository transactionRepository;

    @EventListener
    public void onMerchantCallbackEvent(MerchantCallbackEvent event) {
        log.info("Sending callback for transaction: {}", event.getTransactionId());

        Optional<Transaction> transaction = transactionRepository.findByOperatorTransactionId(event.getTransactionId());
        if (transaction.isPresent()) {
            CompletableFuture<CallbackResponse> callbackResponse = callbackService.sendCallback(transaction.get());

            callbackResponse.thenAccept(callbackResponse1 -> {
                if (transaction.get().getStatus().equals(TransactionStatus.SUCCESS)) {
                    transaction.get().setResponseCode(200);
                } else {
                    transaction.get().setResponseCode(2000);
                }
                transaction.get().setMerchantResponseCode(callbackResponse1.getResponseCode());
                transactionRepository.save(transaction.get());
            });
            return;
        }


        Optional<TransactionFinal> transactionFinal = transactionFinalRepository.findByOperatorTransactionId(event.getTransactionId());
        if (transactionFinal.isPresent()) {
            CompletableFuture<CallbackResponse> callbackResponse = callbackService.sendCallback(transactionFinal.get());

            callbackResponse.thenAccept(callbackResponse1 -> {
                if (transactionFinal.get().getStatus().equals(TransactionStatus.SUCCESS)) {
                    transactionFinal.get().setResponseCode(200);
                } else {
                    transactionFinal.get().setResponseCode(2000);
                }
                transactionFinal.get().setMerchantResponseCode(callbackResponse1.getResponseCode());
                transactionFinalRepository.save(transactionFinal.get());
            });
        }
    }

}
