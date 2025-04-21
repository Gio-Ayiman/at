package pro.bakoai.apipvittransaction.repositories;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import pro.bakoai.apipvittransaction.entities.Operator;
import pro.bakoai.apipvittransaction.entities.OperatorTypeTransaction;
import pro.bakoai.apipvittransaction.entities.SystemAccount;
import pro.bakoai.apipvittransaction.entities.TypeTransaction;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.services.SystemAccountService;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class SystemAccountResourceRepositoryTest {

    @MockBean
    private SystemAccountRepository systemAccountRepository;

    @Autowired
    private SystemAccountService systemAccountService;

    @Test
    void testFindByOperatorAndTypeTransaction() {

        // 1. Créer l'opérateur
        Operator airtel = new Operator();
        airtel.setCode("AIRTEL_MONEY");

        // 2. Créer le type de transaction
        TypeTransaction paiement = new TypeTransaction();
        paiement.setId(1L);
        paiement.setName(TransactionOperation.PAYMENT.name());

        // 3. Créer la jointure operator_type_transaction
        OperatorTypeTransaction ott = new OperatorTypeTransaction();
        ott.setOperator(airtel);
        ott.setTypeTransaction(paiement);

        // 4. Créer un compte système
        SystemAccount sa = new SystemAccount();
        sa.setCode("RIB-0001");
        sa.setOperatorTypeTransaction(ott);
        systemAccountRepository.save(sa);

        Mockito.when(systemAccountRepository.findByOperatorAndTypeTransaction("AIRTEL_MONEY", "PAYMENT")).thenReturn(Optional.of(sa));

        Optional<SystemAccount> result = systemAccountRepository.findByOperatorAndTypeTransaction(pro.bakoai.apipvittransaction.enums.Operator.AIRTEL_MONEY.name(), TransactionOperation.PAYMENT.name());

        // 6. Vérification
        assertThat(result).isPresent();
        assertThat(result.get().getCode()).isEqualTo("RIB-0001");
    }
}