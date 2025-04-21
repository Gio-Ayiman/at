package pro.bakoai.apipvittransaction.services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pro.bakoai.apipvittransaction.core.exceptions.UnprocessableOperationException;
import pro.bakoai.apipvittransaction.core.exceptions.enums.ErrorEnum;
import pro.bakoai.apipvittransaction.core.utils.Helper;
import pro.bakoai.apipvittransaction.entities.AccountBalanceResponse;
import pro.bakoai.apipvittransaction.entities.MerchantInternalBalance;
import pro.bakoai.apipvittransaction.enums.Operator;
import pro.bakoai.apipvittransaction.enums.SequenceName;
import pro.bakoai.apipvittransaction.http.services.AirtelService;
import pro.bakoai.apipvittransaction.http.services.MoovService;
import pro.bakoai.apipvittransaction.resources.AirtelAccountBalanceResponse;

@Slf4j
@Service
@RequiredArgsConstructor
public class MerchantBalanceService {
    private final MoovService moovService;
    private final AirtelService airtelService;

    @PersistenceContext
    private EntityManager entityManager;

    public AccountBalanceResponse getBalance(String phoneNumber){
        log.info("#### MerchantBalanceService.getBalance({}) #### ", phoneNumber);

        Operator operator = Helper.getGabonRightOperator(phoneNumber);

        switch (operator) {
            case MOOV_MONEY -> {
                Long nextVal = Helper.getSequenceNextVal(entityManager, SequenceName.TRANSACTION_REF_SEQ.getValue());
                String reference = Helper.generateRef(nextVal);
                MerchantInternalBalance merchantInternalBalance = moovService.getMerchantBalance(Helper.normalizeGabonPhoneNumber(phoneNumber), reference);

                return AccountBalanceResponse.builder()
                        .currentBalance(merchantInternalBalance.getCurrentBalance())
                        .build();
            }

            case AIRTEL_MONEY -> {
                return null;
            }

            default -> throw new UnprocessableOperationException(ErrorEnum.OPERATOR_FEATURE_NOT_IMPLEMENTED);
        }


    }


    public AccountBalanceResponse getMoovBalance() {
        log.info("getMoovBalance()");

        Long nextVal = Helper.getSequenceNextVal(entityManager, SequenceName.TRANSACTION_REF_SEQ.getValue());
        String reference = Helper.generateRef(nextVal);

        MerchantInternalBalance balance = moovService.getMerchantBalance(reference);

        return AccountBalanceResponse.builder()
                .currentBalance(balance.getCurrentBalance())
                .currency(balance.getCurrency())
                .build();
    }


    public AirtelAccountBalanceResponse getAirtelBalance() {
        log.info("getAirtelBalance()");
        return airtelService.getAccountBalance();
    }
}
