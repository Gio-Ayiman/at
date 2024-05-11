package pro.bakoai.apipvittransaction.validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import pro.bakoai.apipvittransaction.entities.TransactionRequest;
import pro.bakoai.apipvittransaction.enums.Service;

public class ValidateCustomerAccountNumberRequiredImpl implements ConstraintValidator<ValidateCustomerAccountNumberRequired, TransactionRequest> {

    @Override
    public boolean isValid(TransactionRequest transactionRequest, ConstraintValidatorContext constraintValidatorContext) {
        if (transactionRequest == null) return true;

        if(transactionRequest.getTransService().equals(Service.RESTLINK) || transactionRequest.getTransService().equals(Service.WEB))
            return true;

        if ((transactionRequest.getTransService().equals(Service.RESTFUL) ) && transactionRequest.getTransMsisdn() == null)
            return false;

        return false;
    }
}
