package pro.bakoai.apipvittransaction.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.entities.Operator;
import pro.bakoai.apipvittransaction.repositories.OperatorRepository;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;

@Service
@Slf4j
@RequiredArgsConstructor
public class OperatorService {
    private final OperatorRepository operatorRepository;

    public Operator findOperatorByCode(String code) {
        log.info("### OperatorService.findOperatorByCode({})", code);

        return operatorRepository.findByCode(code)
                .orElseThrow(() -> new UnprocessableOperationException(ErrorEnum.OPERATOR_NOT_FOUND));
    }
}
