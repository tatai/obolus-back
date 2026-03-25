package es.tatai.obolus.back.application.validation;

import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.domain.repository.TransactionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TransactionIsAvailableValidatorTest {

	@InjectMocks
	private TransactionIsAvailableValidator validator;

	@Mock
	private TransactionRepository transactionRepository;

	@Test
	void given_null_input_then_return_true() {
		assertTrue(this.validator.isValid(null, null));
	}

	@Test
	void given_input_then_check_if_it_is_valid() {
		this.validator.isValid(FakeUuid.uuid(5), null);

		verify(this.transactionRepository).isValid(FakeUuid.uuid(5));
	}

	@Test
	void given_input_when_transaction_is_valid_then_return_true() {
		when(this.transactionRepository.isValid(any())).thenReturn(true);

		assertTrue(this.validator.isValid(FakeUuid.uuid(8), null));
	}

	@Test
	void given_input_when_transaction_is_not_valid_then_return_false() {
		assertFalse(this.validator.isValid(FakeUuid.uuid(14), null));
	}

}
