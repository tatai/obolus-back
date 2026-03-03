package es.tatai.accounting.back.application.validation;

import es.tatai.accounting.back.application.request.OnRequestStatus;
import es.tatai.accounting.back.application.request.ProductOnRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;

import static java.util.Objects.isNull;

@RequiredArgsConstructor
public class ProductIsAvailableValidator implements ConstraintValidator<ProductIsAvailable, ProductOnRequest> {

	@Override
	public boolean isValid(ProductOnRequest product, ConstraintValidatorContext context) {
		if(isNull(product) || product.getStatus() == OnRequestStatus.NULL) {
			return true;
		}
		else if(product.getStatus() == OnRequestStatus.INVALID) {
			context.disableDefaultConstraintViolation();
			context.buildConstraintViolationWithTemplate("{invalidMessage}")
				.addConstraintViolation();
			return false;
		}
		else if(product.getStatus() == OnRequestStatus.UNAVAILABLE) {
			context.disableDefaultConstraintViolation();
			context.buildConstraintViolationWithTemplate("{unavailableMessage}")
				.addConstraintViolation();
			return false;
		}

		return true;
	}

}



