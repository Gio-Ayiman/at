package pro.bakoai.apipvittransaction.services.fees.airtel;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import pro.bakoai.apipvittransaction.entities.TransactionFinal;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.repositories.TransactionFinalRepository;
import pro.bakoai.apipvittransaction.services.TransactionServiceV2;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
class AirtelStandardCommissionProcessorTest {

    @Mock
    private TransactionFinalRepository transactionFinalRepository;

    @Mock
    private TransactionServiceV2 transactionService;

    @Mock
    private EntityManager entityManager;

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @InjectMocks
    private AirtelStandardCommissionProcessor processor;

    private final LocalDateTime now = LocalDateTime.now();

    @BeforeEach
    void setUp() {
        processor = spy(new AirtelStandardCommissionProcessor(
                transactionFinalRepository, transactionService, entityManager, eventPublisher
        ));
    }

    @Test
    void shouldProcessCommissionSuccessfully() {
        // GIVEN - Transactions simulées
        List<TransactionFinal> transactions = List.of(
                TransactionFinal.builder()
                        .id(1L)
                        .operator(Operator.AIRTEL_MONEY)
                        .amount(1000.0)
                        .fees(100.0)
                        .commissionChecked(false)
                        .transactionDate(now.minusDays(1))
                        .operation(TransactionOperation.PAYMENT)
                        .build()
        );

        when(transactionFinalRepository.findAllByOperatorAndCommissionCheckedAndOperationAndTransactionDateBetween(
                eq(Operator.AIRTEL_MONEY), eq(false), eq(TransactionOperation.PAYMENT), any(), any(), any()))
                .thenReturn(transactions);

//        when(processor.calculateTotalCommission(transactions)).thenReturn(100.0);
//        when(processor.generateCommissionReference()).thenReturn();

        doReturn(100.0).when(processor).calculateTotalCommission(transactions);


        // WHEN - Exécution de la méthode
        processor.processCommission(10, "077416546", "DISBURSEMENT", TransactionOperation.PAYMENT);

        // THEN - Vérifications
        verify(transactionFinalRepository, times(1)).saveAll(transactions);
        verify(eventPublisher, times(1)).publishEvent(any());
    }
}