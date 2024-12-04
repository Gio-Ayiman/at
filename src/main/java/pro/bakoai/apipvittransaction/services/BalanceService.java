package pro.bakoai.apipvittransaction.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.entities.AccountOperation;
import pro.bakoai.apipvittransaction.enums.Sens;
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

        switch (sens) {
            case CREDIT -> accountOperation.setBalance(accountOperation.getBalance() + amount);
            case DEBIT -> {
                if (accountOperation.getBalance() < amount) {
                    throw new UnprocessableOperationException(ErrorEnum.OPERATION_ACCOUNT_INSUFFICIENT_BALANCE);
                }

                accountOperation.setBalance(accountOperation.getBalance() - amount);
            }
        }

        accountOperationRepository.save(accountOperation);
    }
}
