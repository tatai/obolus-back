package es.tatai.obolus.back.application.validation;

import es.tatai.obolus.back.domain.repository.TransactionRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

import static java.util.Objects.isNull;

@RequiredArgsConstructor
public class TransactionIsAvailableValidator implements ConstraintValidator<TransactionIsAvailable, UUID> {

	private final TransactionRepository transactionRepository;

	@Override
	public boolean isValid(UUID transactionId, ConstraintValidatorContext context) {
		return isNull(transactionId) || this.transactionRepository.isValid(transactionId);
	}

}
