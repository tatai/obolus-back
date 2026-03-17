package es.tatai.obolus.back.application.validation;

import es.tatai.obolus.back.domain.repository.CategoryGroupRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

import static java.util.Objects.isNull;

@RequiredArgsConstructor
public class CategoryGroupIdIsAvailableValidator implements ConstraintValidator<CategoryGroupIdIsAvailable, UUID> {

	private final CategoryGroupRepository categoryGroupRepository;

	@Override
	public boolean isValid(UUID categoryGroupId, ConstraintValidatorContext context) {
		return isNull(categoryGroupId) || this.categoryGroupRepository.isValid(categoryGroupId);
	}

}

