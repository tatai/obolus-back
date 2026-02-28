package es.tatai.accounting.back.application.validation;

import es.tatai.accounting.back.domain.repository.AccountRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@RequiredArgsConstructor
public class AccountIsAvailableValidator implements ConstraintValidator<AccountIsAvailable, UUID> {

	private final AccountRepository accountRepository;

	@Override
	public boolean isValid(UUID accountId, ConstraintValidatorContext context) {
		if (accountId == null) {
			return true;
		}
		return this.accountRepository.isValid(accountId);
	}

}
