package pro.bakoai.apipvittransaction.services;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.exceptions.EntityNotFoundException;
import pro.bakoai.apipvittransaction.entities.TypeTransaction;
import pro.bakoai.apipvittransaction.repositories.TypeTransactionRepository;

@Slf4j
@Service
@AllArgsConstructor
public class TypeTransactionService {
    private TypeTransactionRepository typeTransactionRepository;

    public TypeTransaction getOne(Long id) {
        log.info("### TypeTransactionService.getOne({})", id);
        return typeTransactionRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(TypeTransaction.class));
    }

    public TypeTransaction getOneByName(String name) {
        log.info("### TypeTransactionService.getOneByName({})", name);
        return typeTransactionRepository.findByName(name).orElseThrow(() -> new EntityNotFoundException(TypeTransaction.class));
    }
}
