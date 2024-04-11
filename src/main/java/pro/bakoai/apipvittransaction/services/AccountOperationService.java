package pro.bakoai.apipvittransaction.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.exceptions.EntityNotFoundException;
import pro.bakoai.apipvittransaction.core.exceptions.NullEntityException;
import pro.bakoai.apipvittransaction.entities.AccountOperation;
import pro.bakoai.apipvittransaction.enums.Sens;
import pro.bakoai.apipvittransaction.repositories.AccountOperationRepository;

@Service
@Slf4j
@Transactional
@RequiredArgsConstructor
public class AccountOperationService {
    private final AccountOperationRepository accountOperationRepository;

    public AccountOperation getOne(Long id) {
        log.info("### AccountOperationService.getOne({})", id);

        if (id == null) {
            log.error("### ERROR. AccountOperationService.getOne: id is null");
            throw new NullEntityException(AccountOperation.class);
        }

        return accountOperationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(AccountOperation.class));
    }

    public AccountOperation getOneByAccountNumber(String accountNumber) {
        log.info("### AccountOperationService.getOneByAccountNumber({})", accountNumber);

        if (accountNumber == null) {
            log.error("### ERROR. AccountOperationService.getOneByAccountNumber: accountNumber is null");
            throw new NullEntityException(AccountOperation.class);
        }

        return accountOperationRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new EntityNotFoundException(AccountOperation.class));
    }

    public AccountOperation updateBalance(String accountNumber, Double amount, Sens sens) {
        log.info("### AccountOperationService.updateBalance({}, {})", accountNumber, amount);

        if (accountNumber == null) {
            log.error("### ERROR. AccountOperationService.updateBalance: id is null");
            throw new NullEntityException(AccountOperation.class);
        }

        AccountOperation accountOperation = accountOperationRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new EntityNotFoundException(AccountOperation.class));

        if (Sens.DEBIT.equals(sens)) {
            accountOperation.setBalance(accountOperation.getBalance() - amount);
        } else {
            accountOperation.setBalance(accountOperation.getBalance() + amount);
        }


        return accountOperationRepository.save(accountOperation);
    }

}
