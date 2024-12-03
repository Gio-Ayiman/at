package pro.bakoai.apipvittransaction.event.listeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import pro.bakoai.apipvittransaction.entities.CallbackResponse;
import pro.bakoai.apipvittransaction.entities.Transaction;
import pro.bakoai.apipvittransaction.entities.TransactionFinal;
import pro.bakoai.apipvittransaction.event.MerchantCallbackEvent;
import pro.bakoai.apipvittransaction.repositories.TransactionFinalRepository;
import pro.bakoai.apipvittransaction.repositories.TransactionRepository;
import pro.bakoai.apipvittransaction.services.CallbackService;

import javax.swing.text.html.Option;
import java.util.Optional;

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
            CallbackResponse callbackResponse = callbackService.sendCallback(transaction.get());
            transaction.get().setMerchantResponseCode(callbackResponse.getResponseCode());
            transactionRepository.save(transaction.get());
            return;
        }


        Optional<TransactionFinal> transactionFinal = transactionFinalRepository.findByOperatorTransactionId(event.getTransactionId());
        if (transactionFinal.isPresent()) {
            CallbackResponse callbackResponse = callbackService.sendCallback(transactionFinal.get());
            transactionFinal.get().setMerchantResponseCode(callbackResponse.getResponseCode());
            transactionFinalRepository.save(transactionFinal.get());
        }
    }
}
