package es.tatai.accounting.back.application.validation;

import es.tatai.accounting.back.domain.repository.CategoryRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

import static java.util.Objects.isNull;

@RequiredArgsConstructor
public class CategoryIdIsAvailableValidator implements ConstraintValidator<CategoryIdIsAvailable, UUID> {

	private final CategoryRepository categoryRepository;

	@Override
	public boolean isValid(UUID id, ConstraintValidatorContext context) {
		return isNull(id) || this.categoryRepository.isValid(id);
	}

}
