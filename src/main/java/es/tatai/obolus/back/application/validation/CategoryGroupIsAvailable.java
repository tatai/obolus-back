package es.tatai.obolus.back.application.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Constraint(validatedBy = CategoryGroupIsAvailableValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface CategoryGroupIsAvailable {

	String message() default "";

	String invalidMessage() default "";

	Class<?>[] groups() default {};

	Class<? extends Payload>[] payload() default {};

}
