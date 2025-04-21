package pro.bakoai.apipvittransaction.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.repositories.TransactionHistoryRepository;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionHistoryService {
    private final TransactionHistoryRepository transactionHistoryRepository;


    public void archiveOldTransactions(int limitMonth) {
        LocalDateTime limitDate = LocalDateTime.now().minusMonths(limitMonth);

        transactionHistoryRepository.archiveOldTransactionHistories(limitDate);
    }
 }
