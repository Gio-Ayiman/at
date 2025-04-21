package pro.bakoai.apipvittransaction.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.exceptions.EntityNotFoundException;
import pro.bakoai.apipvittransaction.core.exceptions.NullEntityException;
import pro.bakoai.apipvittransaction.entities.TransactionFinal;
import pro.bakoai.apipvittransaction.entities.TransactionInstantResponse;
import pro.bakoai.apipvittransaction.entities.TransactionRequest;
import pro.bakoai.apipvittransaction.mappers.TransactionMapper;
import pro.bakoai.apipvittransaction.repositories.TransactionFinalRepository;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@Slf4j
@Transactional
@RequiredArgsConstructor
public class TransactionFinalService {
    private final TransactionFinalRepository transactionFinalRepository;
    private final TransactionMapper transactionMapper;


    public TransactionRequest getOne(Long id) {
        log.info("### TransactionFinalService.getOne({})", id);

        if (id == null) {
            log.error("### ERROR. TransactionFinalService.getOne: TransactionId is null");
            throw new NullEntityException(Long.class);
        }

        TransactionFinal transaction = transactionFinalRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(TransactionFinal.class));

        return transactionMapper.toTransactionRequest(transaction);
    }

    public TransactionFinal getEntity(Long id) {
        log.info("### TransactionFinalService.getEntity({})", id);

        if (id == null) {
            log.error("### ERROR. TransactionFinalService.getEntity: TransactionId is null");
            throw new NullEntityException(Long.class);
        }

        return transactionFinalRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(TransactionFinal.class));
    }

    public List<TransactionFinal> getAll() {
        log.info("### TransactionFinalService.getAll()");

        return transactionFinalRepository.findAll();
    }

    public List<TransactionRequest> getAllToRequest() {
        log.info("### TransactionFinalService.getAll()");

        return transactionFinalRepository
                .findAll()
                .stream()
                .map(transactionMapper::toTransactionRequest)
                .toList();
    }


}
