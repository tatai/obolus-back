package es.tatai.accounting.back.application.validation;

import es.tatai.accounting.back.domain.repository.PlaceRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

import static java.util.Objects.isNull;

@RequiredArgsConstructor
public class PlaceIdIsAvailableValidator implements ConstraintValidator<PlaceIdIsAvailable, UUID> {

	private final PlaceRepository placeRepository;

	@Override
	public boolean isValid(UUID id, ConstraintValidatorContext context) {
		return isNull(id) || this.placeRepository.isValid(id);
	}

}
