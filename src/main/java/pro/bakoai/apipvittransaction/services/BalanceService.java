package pro.bakoai.apipvittransaction.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.AccountOperation;
import pro.bakoai.apipvittransaction.enums.Sens;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.repositories.AccountOperationRepository;

@Slf4j
@Service
@RequiredArgsConstructor
public class BalanceService {
    private final AccountOperationRepository accountOperationRepository;

    @Transactional
    public void updateBalance(AccountOperation accountOperation, Double amount, Sens sens, boolean isMerchantFinalTransaction) {
        log.info("### AccountOperationService.updateBalance({}, {})", accountOperation.getCode(), amount);

        if (isMerchantFinalTransaction) return;
        AccountOperation lockedAccount = accountOperationRepository.findByIdWithLock(accountOperation.getId());
        log.info("#### Current balance {}", lockedAccount.getBalance());

        Double updatedBalance = calculateNewBalance(lockedAccount.getBalance(), amount, sens);
        lockedAccount.setBalance(updatedBalance);


        /*switch (sens) {
            case CREDIT -> accountOperation.setBalance(accountOperation.getBalance() + amount);
            case DEBIT -> {
                if (accountOperation.getBalance() < amount) {
                    throw new UnprocessableOperationException(ErrorEnum.OPERATION_ACCOUNT_INSUFFICIENT_BALANCE);
                }

                accountOperation.setBalance(accountOperation.getBalance() - amount);
            }
        }*/

        AccountOperation saved = accountOperationRepository.save(lockedAccount);

        log.info("#### After balance {}", saved.getBalance());
    }

    @Transactional
    public AccountOperation updateBalance(String accountOperationCode, Double amount, Sens sens, boolean isMerchantFinalTransaction) {
        if (isMerchantFinalTransaction) return null;

        AccountOperation lockedAccount = accountOperationRepository.findByCodeWithLock(accountOperationCode);


        Double updatedBalance = calculateNewBalance(lockedAccount.getBalance(), amount, sens);
        lockedAccount.setBalance(updatedBalance);

        return accountOperationRepository.save(lockedAccount);
    }

    private Double calculateNewBalance(Double currentBalance, Double amount, Sens sens) {
        if (currentBalance == null || amount == null || sens == null) {
            throw new IllegalArgumentException("Arguments cannot be null");
        }

        return switch (sens) {
            case CREDIT -> {
                currentBalance += amount;
                yield currentBalance;
            }
            case DEBIT -> {
                currentBalance -= amount;
                yield currentBalance;
                /*if (currentBalance.compareTo(amount) < 0) {
                    throw new UnprocessableOperationException(ErrorEnum.OPERATION_ACCOUNT_INSUFFICIENT_BALANCE);
                }*/
            }
            default -> throw new UnprocessableOperationException(ErrorEnum.UNPROCESSABLE_OPERATION);
        };
    }

}
