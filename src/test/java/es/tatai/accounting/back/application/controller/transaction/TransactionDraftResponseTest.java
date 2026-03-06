package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.FakeClock;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@ExtendWith(MockitoExtension.class)
class TransactionDraftResponseTest {

	@Test
	void given_values_then_return_them() {
		TransactionDraftResponse response = new TransactionDraftResponse()
			.setDate(FakeClock.date(4))
			.setText("::text::")
			.setAmount(BigDecimal.valueOf(123.45));

		assertEquals(FakeClock.date(4), response.getDate());
		assertEquals("::text::", response.getText());
		assertEquals(BigDecimal.valueOf(123.45), response.getAmount());
	}

	@Test
	void given_values_when_optional_are_not_set_then_return_empty() {
		TransactionDraftResponse response = new TransactionResponseBuilder().build(5)
			.setDate(null)
			.setText(null)
			.setAmount(null);

		assertNull(response.getDate());
		assertNull(response.getText());
		assertNull(response.getAmount());
	}

}

