package es.tatai.accounting.back.application.validation;

import es.tatai.accounting.back.domain.repository.AccountRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

import static java.util.Objects.isNull;

@RequiredArgsConstructor
public class AccountIsAvailableValidator implements ConstraintValidator<AccountIsAvailable, UUID> {

	private final AccountRepository accountRepository;

	@Override
	public boolean isValid(UUID accountId, ConstraintValidatorContext context) {
		return isNull(accountId) || this.accountRepository.isValid(accountId);
	}

}
