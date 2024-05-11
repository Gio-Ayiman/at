package pro.bakoai.apipvittransaction.validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import pro.bakoai.apipvittransaction.entities.TransactionRequest;
import pro.bakoai.apipvittransaction.enums.TransactionOperation;

public class ValidateTransTypeRequiredImpl implements ConstraintValidator<ValidateTransTypeRequired, TransactionRequest> {

    @Override
    public boolean isValid(TransactionRequest transactionRequest, ConstraintValidatorContext constraintValidatorContext) {
        if (transactionRequest == null) return true;

        return !transactionRequest.getTransOperation().equals(TransactionOperation.GIVE_CHANGE) && transactionRequest.getTransType() == null;
    }
}
