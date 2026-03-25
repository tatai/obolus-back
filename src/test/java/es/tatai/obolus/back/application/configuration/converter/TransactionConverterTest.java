package es.tatai.obolus.back.application.configuration.converter;

import es.tatai.obolus.back.application.exception.ResourceNotFoundByConverterException;
import es.tatai.obolus.back.domain.model.Transaction;
import es.tatai.obolus.back.domain.model.TransactionBuilder;
import es.tatai.obolus.back.domain.repository.TransactionRepository;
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
class TransactionConverterTest {

	@InjectMocks
	private TransactionConverter converter;

	@Mock
	private TransactionRepository transactionRepository;

	@Test
	void given_id_when_does_not_have_valid_format_then_expect_error() {
		assertThrows(
			ResourceNotFoundByConverterException.class,
			() -> this.converter.convert("::invalid-uuid::")
		);
	}

	@Test
	void given_id_then_load_resource() {
		when(this.transactionRepository.find(any())).thenReturn(Optional.of(new TransactionBuilder().build(3)));

		this.converter.convert("a1b2c3d4-e5f6-7890-abcd-ef1234567890");

		verify(this.transactionRepository).find(UUID.fromString("a1b2c3d4-e5f6-7890-abcd-ef1234567890"));
	}

	@Test
	void given_id_when_resource_is_available_then_return_it() {
		when(this.transactionRepository.find(any())).thenReturn(Optional.of(new TransactionBuilder().build(6)));

		Transaction transaction = this.converter.convert("b2c3d4e5-f6a7-8901-bcde-f12345678901");

		assertEquals(new TransactionBuilder().build(6), transaction);
	}

	@Test
	void given_id_when_resource_is_not_available_then_expect_error() {
		when(this.transactionRepository.find(any())).thenReturn(Optional.empty());

		assertThrows(
			ResourceNotFoundByConverterException.class,
			() -> this.converter.convert("c3d4e5f6-a7b8-9012-cdef-123456789012")
		);
	}

}
