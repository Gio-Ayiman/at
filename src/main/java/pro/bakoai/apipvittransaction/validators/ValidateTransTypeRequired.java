package pro.bakoai.apipvittransaction.validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Target({ElementType.TYPE})
@Constraint(validatedBy = ValidateTransTypeRequiredImpl.class)
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidateTransTypeRequired {
    String message() default "The field transType is mandatory for GIVE_CHANGE operation";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
