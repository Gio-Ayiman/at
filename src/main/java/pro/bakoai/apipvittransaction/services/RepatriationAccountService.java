package pro.bakoai.apipvittransaction.services;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.entities.RepatriationAccount;
import pro.bakoai.apipvittransaction.entities.RepatriationOperator;
import pro.bakoai.apipvittransaction.repositories.RepatriationAccountRepository;

@Service
@Slf4j
@AllArgsConstructor
public class RepatriationAccountService {
    private RepatriationAccountRepository repatriationAccountRepository;


}
