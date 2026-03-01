package es.tatai.accounting.back.application.validation;

import es.tatai.accounting.back.domain.repository.CategoryRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

import static java.util.Objects.isNull;

@RequiredArgsConstructor
public class CategoryIsAvailableValidator implements ConstraintValidator<CategoryIsAvailable, UUID> {

	private final CategoryRepository categoryRepository;

	@Override
	public boolean isValid(UUID categoryId, ConstraintValidatorContext context) {
		return isNull(categoryId) || this.categoryRepository.isValid(categoryId);
	}

}

