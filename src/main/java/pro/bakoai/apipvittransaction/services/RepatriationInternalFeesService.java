package pro.bakoai.apipvittransaction.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.config.NotificationProperties;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.entities.RepatriationInternalFees;
import pro.bakoai.apipvittransaction.entities.dtos.NotificationDto;
import pro.bakoai.apipvittransaction.enums.NotificationChannel;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
import pro.bakoai.apipvittransaction.mappers.RepatriationInternalFeesMapper;
import pro.bakoai.apipvittransaction.repositories.RepatriationInternalFeesRepository;
import pro.bakoai.apipvittransaction.services.fees.airtel.CommissionCreated;
import pro.bakoai.apipvittransaction.utils.NotificationUtil;

import java.time.format.DateTimeFormatter;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class RepatriationInternalFeesService {
    private final RepatriationInternalFeesRepository repatriationInternalFeesRepository;
    private final RepatriationInternalFeesMapper repatriationInternalFeesMapper;


    @Transactional
    public RepatriationInternalFees save(CommissionCreated commissionCreated) {
        log.info("Saving commission internal fees with reference {}", commissionCreated.getCommissionReference());
        log.debug("Saving commission internal fees {}", commissionCreated);

        RepatriationInternalFees repatriationInternalFees = repatriationInternalFeesMapper.toRepatriationInternalFees(commissionCreated);

        return repatriationInternalFeesRepository.save(repatriationInternalFees);
    }


    public NotificationDto formatMessage(RepatriationInternalFees repatriationInternalFees, NotificationChannel channel, NotificationProperties notificationProperties) {
        log.info("Sending notification internal fees {}", repatriationInternalFees.getReference());

        String type = TransactionOperation.getReadableFrenchName(repatriationInternalFees.getOperation());
        String formattedDate = repatriationInternalFees.getTransactionDate().minusDays(1).format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));


        Map<String, String> params = Map.of(
                "type", type,
                "reference", repatriationInternalFees.getReference(),
                "date", formattedDate,
                "amount", String.valueOf(repatriationInternalFees.getAmount()),
                "currency", repatriationInternalFees.getCurrency(),
                "phoneNumber", repatriationInternalFees.getPhoneNumber()
        );

        String message = NotificationUtil.formatMessage(notificationProperties.getRepatriationPvitMessage(), params);

        if (message == null) {
            log.error("Message for repatriation internal fees is null");
            throw new UnprocessableOperationException(ErrorEnum.INTERNAL_SERVER_ERROR);
        }

        if (!repatriationInternalFees.isSuccess()) {
            message = "ECHEC ".concat(message);
        }

        return NotificationDto.builder()
                .title(notificationProperties.getRepatriationPvitFeesTitle())
                .message(message)
                .recipients(String.join(",", notificationProperties.getRepatriationPvitFeesRecipients()))
                .channel(channel.getValue())
                .build();

    };
}
