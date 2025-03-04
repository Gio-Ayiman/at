package pro.bakoai.apipvittransaction.services.fees;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import pro.bakoai.apipvittransaction.entities.TransactionFinal;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.services.fees.airtel.AbstractAirtelCommissionProcessor;
import pro.bakoai.apipvittransaction.services.fees.airtel.AirtelStandardCommissionProcessor;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class AbstractCommissionProcessorTest {

    @MockBean
    private AbstractAirtelCommissionProcessor processor;

    @Test
    void calculateTotalCommission() {
        LocalDateTime transactionDate = LocalDateTime.now().minusDays(1);

        List<TransactionFinal> transactions = List.of(
                TransactionFinal.builder()
                        .amount(1000.00)
                        .fees(100.0)
                        .operator(Operator.AIRTEL_MONEY)
                        .operation(TransactionOperation.GIVE_CHANGE)
                        .commissionChecked(false)
                        .transactionDate(transactionDate)
                        .build(),
                TransactionFinal.builder()
                        .amount(1000.00)
                        .fees(150.0)
                        .operator(Operator.AIRTEL_MONEY)
                        .operation(TransactionOperation.GIVE_CHANGE)
                        .commissionChecked(false)
                        .transactionDate(transactionDate)
                        .build(),
                TransactionFinal.builder()
                        .amount(1000.00)
                        .fees(150.0)
                        .operator(Operator.AIRTEL_MONEY)
                        .operation(TransactionOperation.GIVE_CHANGE)
                        .commissionChecked(true)
                        .transactionDate(transactionDate)
                        .build(),
                TransactionFinal.builder()
                        .amount(1000.00)
                        .fees(100.0)
                        .operator(Operator.AIRTEL_MONEY)
                        .operation(TransactionOperation.PAYMENT)
                        .commissionChecked(true)
                        .transactionDate(transactionDate)
                        .build()
        );

        Mockito.when(processor.calculateTotalCommission(transactions)).thenCallRealMethod();

        double totalCommission = processor.calculateTotalCommission(transactions);

        assertEquals(500.00, totalCommission);
    }

    @Test
    void generateCommissionReference() {
    }

    @Test
    void updateCommissionStatus() {
    }

    @Test
    void publishCommissionCreated() {
    }
}