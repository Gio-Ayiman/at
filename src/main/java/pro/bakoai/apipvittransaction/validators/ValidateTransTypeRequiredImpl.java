package pro.bakoai.apipvittransaction.validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.extern.slf4j.Slf4j;
import pro.bakoai.apipvittransaction.entities.TransactionRequest;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;
@Slf4j
public class ValidateTransTypeRequiredImpl implements ConstraintValidator<ValidateTransTypeRequired, TransactionRequest> {

    @Override
    public boolean isValid(TransactionRequest transactionRequest, ConstraintValidatorContext constraintValidatorContext) {
        if (transactionRequest == null) return true;

        if (transactionRequest.getTransOperation().equals(TransactionOperation.GIVE_CHANGE) && transactionRequest.getTransType() == null) return false;

        return true;
    }
}
