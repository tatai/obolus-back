package es.tatai.accounting.back.application.validation;

import es.tatai.accounting.back.domain.repository.ProductRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

import static java.util.Objects.isNull;

@RequiredArgsConstructor
public class ProductIdIsAvailableValidator implements ConstraintValidator<ProductIdIsAvailable, UUID> {

	private final ProductRepository productRepository;

	@Override
	public boolean isValid(UUID productId, ConstraintValidatorContext context) {
		return isNull(productId) || this.productRepository.isValid(productId);
	}

}



