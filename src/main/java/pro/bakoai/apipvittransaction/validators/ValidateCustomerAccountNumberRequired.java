package pro.bakoai.apipvittransaction.validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Target({ElementType.TYPE})
@Constraint(validatedBy = ValidateCustomerAccountNumberRequiredImpl.class)
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidateCustomerAccountNumberRequired {
    String message() default "The field msisdn is mandatory for RESTFUL service";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
