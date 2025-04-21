package pro.bakoai.apipvittransaction.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.entities.SystemAccount;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.repositories.SystemAccountRepository;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class SystemAccountService {
    private final SystemAccountRepository systemAccountRepository;


    public Optional<SystemAccount> getAccountByName(String name) {
        log.info("getAccountByName called {}", name);

        return systemAccountRepository.findByName(name);
    }


    public Optional<SystemAccount> getAccountById(Long id) {
        log.info("getAccountById called {}", id);

        return systemAccountRepository.findById(id);
    }

    public Optional<SystemAccount> getAccountByCode(String code) {
        log.info("getAccountByCode called {}", code);

        return systemAccountRepository.findByCode(code);
    }

    @Transactional
    public Optional<SystemAccount> getByOperatorAndTypeTransaction(Operator operator, TransactionOperation operation) {
        log.info("getByOperatorAndTypeTransaction called {}", operator);

        return systemAccountRepository.findByOperatorAndTypeTransaction(operator.name(), operation.name());
    }

    public void save(SystemAccount systemAccount) {
        log.info("save called {}", systemAccount);
        systemAccountRepository.save(systemAccount);
    }


}
