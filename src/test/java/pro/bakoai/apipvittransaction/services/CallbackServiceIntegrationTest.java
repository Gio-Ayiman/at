package pro.bakoai.apipvittransaction.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.boot.test.mock.mockito.SpyBean;
import pro.bakoai.apipvittransaction.entities.CallbackRequest;
import pro.bakoai.apipvittransaction.entities.CallbackResponse;
import pro.bakoai.apipvittransaction.entities.Transaction;
import pro.bakoai.apipvittransaction.entities.TransactionFinal;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.TransactionCharge;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.enums.TransactionStatus;
import pro.bakoai.apipvittransaction.event.CallbackResponseEvent;
import pro.bakoai.apipvittransaction.event.listeners.CallbackResponseListener;
import pro.bakoai.apipvittransaction.http.services.ApiMerchantService;
import pro.bakoai.apipvittransaction.repositories.TransactionFinalRepository;
import pro.bakoai.apipvittransaction.repositories.TransactionRepository;
import pro.bakoai.apipvittransaction.services.callback.CallbackServiceImpl;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@SpringBootTest
@AutoConfigureMockMvc
class CallbackServiceIntegrationTest {

    @Autowired
    private CallbackServiceImpl callbackService;

    @SpyBean
    private CallbackResponseListener callbackResponseListener;

    @MockBean
    private TransactionRepository transactionRepository; // Mock du repository

    @MockBean
    private TransactionFinalRepository transactionFinalRepository; // Mock du repository final

    @MockBean
    private ApiMerchantService apiMerchantService;

    @BeforeEach
    void setUp() {
        reset(transactionRepository, transactionFinalRepository, apiMerchantService);
    }

    @Test
    void testSendCallbackAndProcessResponse_Success() {
        // Simuler une transaction dans la base
        Transaction transaction = new Transaction();
        transaction.setOperatorTransactionId("TX123");
        transaction.setAmount(100.0);
        transaction.setFees(12.0);
        transaction.setStatus(TransactionStatus.SUCCESS);
        transaction.setTransactionId("TX1231");
        transaction.setMsisdn("074416546");
        transaction.setOperation(TransactionOperation.PAYMENT);
        transaction.setCharge(TransactionCharge.MERCHANT);
        transaction.setFreeInfo("");
        transaction.setResponseCode(200);
        transaction.setCallbackUrl("https");
        transaction.setOperator(Operator.MOOV_MONEY);
        transaction.setCallbackContentType(null);  // Par défaut, JSON

        when(transactionRepository.findByOperatorTransactionId("TX123"))
                .thenReturn(Optional.of(transaction));

        // Simuler la réponse de l'API des marchands
        CallbackResponse mockResponse = new CallbackResponse(200, "TX123");
        when(apiMerchantService.sendCallback(any())).thenReturn(mockResponse);

        // Appeler `sendCallback`
        callbackService.sendCallback(transaction);

        // Vérifier que `apiMerchantService.sendCallback` a bien été appelé
        ArgumentCaptor<CallbackRequest> requestCaptor = ArgumentCaptor.forClass(CallbackRequest.class);
        verify(apiMerchantService, times(1)).sendCallback(requestCaptor.capture());

        CallbackRequest sentRequest = requestCaptor.getValue();
        assertThat(sentRequest.getTransactionId()).isEqualTo("TX123");

        // Simuler la réception de l'événement de callback
        callbackResponseListener.onCallbackResponse(new CallbackResponseEvent(this, mockResponse));

        // Vérifier que la transaction a bien été mise à jour
        Optional<Transaction> updatedTransaction = transactionRepository.findByOperatorTransactionId("TX123");
        assertThat(updatedTransaction).isPresent();
        assertThat(updatedTransaction.get().getMerchantResponseCode()).isEqualTo(200);
    }

    @Test
    void testSendCallbackAndProcessResponse_TransactionNotFound() {
        when(transactionRepository.findByOperatorTransactionId("UNKNOWN"))
                .thenReturn(Optional.empty());
        when(transactionFinalRepository.findByOperatorTransactionId("UNKNOWN"))
                .thenReturn(Optional.empty());

        // Simuler une transaction qui n'existe pas
        CallbackResponse mockResponse = new CallbackResponse(404, "UNKNOWN");
        when(apiMerchantService.sendCallback(any())).thenReturn(mockResponse);

        // Simuler la réception de l'événement de callback
        callbackResponseListener.onCallbackResponse(new CallbackResponseEvent(this, mockResponse));

        // Vérifier que la transaction n'existe pas et n'a pas été mise à jour
        Optional<Transaction> updatedTransaction = transactionRepository.findByOperatorTransactionId("UNKNOWN");
        Optional<TransactionFinal> updatedTransactionFinal = transactionFinalRepository.findByOperatorTransactionId("UNKNOWN");

        assertThat(updatedTransaction).isEmpty();
        assertThat(updatedTransactionFinal).isEmpty();
    }
}
