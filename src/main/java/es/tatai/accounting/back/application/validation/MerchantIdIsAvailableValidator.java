package es.tatai.accounting.back.application.validation;

import es.tatai.accounting.back.domain.repository.MerchantRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

import static java.util.Objects.isNull;

@RequiredArgsConstructor
public class MerchantIdIsAvailableValidator implements ConstraintValidator<MerchantIdIsAvailable, UUID> {

	private final MerchantRepository merchantRepository;

	@Override
	public boolean isValid(UUID id, ConstraintValidatorContext context) {
		return isNull(id) || this.merchantRepository.isValid(id);
	}

}
