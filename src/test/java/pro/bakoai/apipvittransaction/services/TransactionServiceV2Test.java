package pro.bakoai.apipvittransaction.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import pro.bakoai.apipvittransaction.entities.AbstractTransaction;
import pro.bakoai.apipvittransaction.entities.Transaction;
import pro.bakoai.apipvittransaction.entities.TransactionFinal;
import pro.bakoai.apipvittransaction.repositories.TransactionFinalRepository;
import pro.bakoai.apipvittransaction.repositories.TransactionRepository;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class TransactionServiceV2Test {

    @InjectMocks
    private TransactionServiceV2 transactionService;

    @Mock
    private TransactionRepository transactionRepository;

    @Mock
    private TransactionFinalRepository transactionFinalRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldCorrectlyCastTransaction() {
        Transaction transaction = Transaction.builder()
                .id(1L)
                .operatorTransactionId("REF123")
                .amount(100.0)
                .build();

        when(transactionRepository.findByOperatorTransactionId("REF123"))
                .thenReturn(Optional.of(transaction));


        Optional<AbstractTransaction> result = transactionService.findByOperatorTransactionId("REF123");

        assertThat(result).isPresent();
        assertThat(result.get()).isInstanceOf(AbstractTransaction.class);
        assertThat(result.get().getId()).isEqualTo(1L);
        assertThat(result.get().getOperatorTransactionId()).isEqualTo("REF123");
        assertThat(result.get().getAmount()).isEqualTo(100.0);

        verify(transactionRepository, times(1)).findByOperatorTransactionId("REF123");
        verify(transactionFinalRepository, never()).findByOperatorTransactionId(any());

    }

    @Test
    void shouldFindInTransactionFinalAndCorrectlyCast() {
        when(transactionFinalRepository.findByOperatorTransactionId("REF123"))
                .thenReturn(Optional.empty());


        TransactionFinal transactionFinal = TransactionFinal.builder()
                .id(1L)
                .operatorTransactionId("REF123")
                .amount(100.0)
                .build();

        when(transactionFinalRepository.findByOperatorTransactionId("REF123"))
                .thenReturn(Optional.of(transactionFinal));

        Optional<AbstractTransaction> result = transactionService.findByOperatorTransactionId("REF123");

        assertThat(result).isPresent();
        assertThat(result.get()).isInstanceOf(AbstractTransaction.class);
        assertThat(result.get().getId()).isEqualTo(1L);
        assertThat(result.get().getOperatorTransactionId()).isEqualTo("REF123");
        assertThat(result.get().getAmount()).isEqualTo(100.0);
        verify(transactionFinalRepository, times(1)).findByOperatorTransactionId("REF123");
        verify(transactionFinalRepository, times(1)).findByOperatorTransactionId(any());


    }

}