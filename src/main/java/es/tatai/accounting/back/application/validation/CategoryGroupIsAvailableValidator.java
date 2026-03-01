package es.tatai.accounting.back.application.validation;

import es.tatai.accounting.back.domain.repository.CategoryGroupRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

import static java.util.Objects.isNull;

@RequiredArgsConstructor
public class CategoryGroupIsAvailableValidator implements ConstraintValidator<CategoryGroupIsAvailable, UUID> {

	private final CategoryGroupRepository categoryGroupRepository;

	@Override
	public boolean isValid(UUID categoryGroupId, ConstraintValidatorContext context) {
		return isNull(categoryGroupId) || this.categoryGroupRepository.isValid(categoryGroupId);
	}

}

