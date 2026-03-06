package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.domain.model.TransactionDraft;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@ExtendWith(MockitoExtension.class)
class TransactionDraftResponseMapperTest {

	@InjectMocks
	private TransactionResponseMapper mapper;

	@Test
	void given_input_then_map_values() {
		TransactionDraftResponse response = this.mapper.map(
			new TransactionDraft(
				Optional.of(FakeClock.date(7)),
				Optional.of("::text::"),
				Optional.of(BigDecimal.valueOf(123.45))
			)
		);

		assertEquals(
			new TransactionDraftResponse()
				.setDate(FakeClock.date(7))
				.setText("::text::")
				.setAmount(BigDecimal.valueOf(123.45)),
			response
		);
	}

	@Test
	void given_input_when_optional_values_are_not_given_then_return_empty() {
		TransactionDraftResponse response = this.mapper.map(
			new TransactionDraft(
				Optional.empty(),
				Optional.empty(),
				Optional.empty()
			)
		);

		assertNull(response.getDate());
		assertNull(response.getText());
		assertNull(response.getAmount());
	}

}

