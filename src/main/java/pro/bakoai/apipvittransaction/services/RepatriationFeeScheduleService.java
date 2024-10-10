package pro.bakoai.apipvittransaction.services;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.entities.RepatriationFeeSchedules;
import pro.bakoai.apipvittransaction.entities.request.RepatriationAccountType;
import pro.bakoai.apipvittransaction.repositories.RepatriationFeeSchedulesRepo;

import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class RepatriationFeeScheduleService {
    private RepatriationFeeSchedulesRepo repo;

    public RepatriationFeeSchedules getById(Long id) {
        log.info("Getting RepatriationFeeSchedule by id: {}", id);
        return repo
                .findById(id)
                .orElseThrow(() -> new UnprocessableOperationException(ErrorEnum.ENTITY_NOT_FOUND));
    }

    public List<RepatriationFeeSchedules> findAllByRepatriationAccountType(RepatriationAccountType repatriationAccountType) {
        return repo.findAllByRepatriationAccountTypeId(repatriationAccountType.getId());
    }
}
