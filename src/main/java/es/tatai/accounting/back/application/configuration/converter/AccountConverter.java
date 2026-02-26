package es.tatai.accounting.back.application.configuration.converter;

import es.tatai.accounting.back.application.exception.ResourceNotFoundByConverterException;
import es.tatai.accounting.back.domain.model.Account;
import es.tatai.accounting.back.domain.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.lang.Nullable;

import java.util.UUID;

@Configuration
@RequiredArgsConstructor
public class AccountConverter implements Converter<String, Account> {

	private final AccountRepository accountRepository;

	@Nullable
	@Override
	public Account convert(String idAsString) {
		UUID id;
		try {
			id = UUID.fromString(idAsString);
		} catch(IllegalArgumentException exception) {
			throw new ResourceNotFoundByConverterException();
		}

		return this.accountRepository.find(id).orElseThrow(ResourceNotFoundByConverterException::new);
	}

}
