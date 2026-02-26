package es.tatai.accounting.back.application.configuration.converter;

import es.tatai.accounting.back.application.exception.ResourceNotFoundByConverterException;
import es.tatai.accounting.back.domain.model.Account;
import es.tatai.accounting.back.domain.model.AccountBuilder;
import es.tatai.accounting.back.domain.repository.AccountRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AccountConverterTest {

	@InjectMocks
	private AccountConverter converter;

	@Mock
	private AccountRepository accountRepository;

	@Test
	void given_id_when_does_not_have_valid_format_then_expect_error() {
		assertThrows(
			ResourceNotFoundByConverterException.class,
			() -> this.converter.convert("::invalid-uuid::")
		);
	}

	@Test
	void given_id_then_load_resource() {
		when(this.accountRepository.find(any())).thenReturn(Optional.of(new AccountBuilder().build(5)));

		this.converter.convert("ba44d7c8-2165-4c4f-a38e-3d2ade244c72");

		verify(this.accountRepository).find(UUID.fromString("ba44d7c8-2165-4c4f-a38e-3d2ade244c72"));
	}

	@Test
	void given_id_when_resource_is_available_then_return_it() {
		when(this.accountRepository.find(any())).thenReturn(Optional.of(new AccountBuilder().build(2)));

		Account account = this.converter.convert("2bf366d8-08aa-4d5d-8d5c-ea820e4abf07");

		assertEquals(new AccountBuilder().build(2), account);
	}

	@Test
	void given_id_when_resource_is_not_available_then_expect_error() {
		when(this.accountRepository.find(any())).thenReturn(Optional.empty());

		assertThrows(
			ResourceNotFoundByConverterException.class,
			() -> this.converter.convert("4600d17f-6e59-4675-be4d-bbca21e78c3b")
		);
	}

}