package es.tatai.obolus.back.application.validation;

import es.tatai.obolus.back.application.controller.product.ProductFileConfigurationRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import static java.util.Objects.isNull;

public class ValidProductFileConfigurationValidator implements ConstraintValidator<ValidProductFileConfiguration, ProductFileConfigurationRequest> {

	@Override
	public boolean isValid(ProductFileConfigurationRequest request, ConstraintValidatorContext context) {
		if (isNull(request) || isNull(request.getFileType())) {
			return true;
		}

		if ("csv".equals(request.getFileType())) {
			return validateCsvFields(request, context);
		}

		return true;
	}

	private boolean validateCsvFields(ProductFileConfigurationRequest request, ConstraintValidatorContext context) {
		context.disableDefaultConstraintViolation();

		boolean valid = true;

		if (isNull(request.getDateFormat())) {
			context.buildConstraintViolationWithTemplate("required")
				.addPropertyNode("dateFormat")
				.addConstraintViolation();
			valid = false;
		} else if (request.getDateFormat().length() < 1 || request.getDateFormat().length() > 128) {
			context.buildConstraintViolationWithTemplate("length")
				.addPropertyNode("dateFormat")
				.addConstraintViolation();
			valid = false;
		}

		if (isNull(request.getSeparator())) {
			context.buildConstraintViolationWithTemplate("required")
				.addPropertyNode("separator")
				.addConstraintViolation();
			valid = false;
		} else if (request.getSeparator().length() != 1) {
			context.buildConstraintViolationWithTemplate("length")
				.addPropertyNode("separator")
				.addConstraintViolation();
			valid = false;
		}

		return valid;
	}

}
