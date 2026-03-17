package es.tatai.obolus.back.application.validation;

import es.tatai.obolus.back.application.request.CategoryGroupOnRequest;
import es.tatai.obolus.back.application.request.OnRequestStatus;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;

import static java.util.Objects.isNull;

@RequiredArgsConstructor
public class CategoryGroupIsAvailableValidator implements ConstraintValidator<CategoryGroupIsAvailable, CategoryGroupOnRequest> {

	@Override
	public boolean isValid(CategoryGroupOnRequest categoryGroup, ConstraintValidatorContext context) {
		if(isNull(categoryGroup) || categoryGroup.getStatus() == OnRequestStatus.NULL) {
			return true;
		}
		else if(categoryGroup.getStatus() == OnRequestStatus.INVALID) {
			context.disableDefaultConstraintViolation();
			context.buildConstraintViolationWithTemplate("{invalidMessage}")
				.addConstraintViolation();
			return false;
		}
		else if(categoryGroup.getStatus() == OnRequestStatus.UNAVAILABLE) {
			context.disableDefaultConstraintViolation();
			context.buildConstraintViolationWithTemplate("{unavailableMessage}")
				.addConstraintViolation();
			return false;
		}

		return true;
	}

}
