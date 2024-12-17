package pro.bakoai.apipvittransaction.core.utils;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import pro.bakoai.apipvittransaction.enums.Operator;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class HelperTest {

    @Test
    void getGabonRightOperator() {
        String phoneNumber = "24174416546";

        assertEquals(Operator.AIRTEL_MONEY, Helper.getGabonRightOperator(phoneNumber));
    }
}