package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.FakeClock;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class TransactionResponseTest {

	@Test
	void given_values_then_return_them() {
		TransactionResponse response = new TransactionResponse(
			FakeClock.date(4),
			"::text::",
			BigDecimal.valueOf(123.45)
		);

		assertEquals(FakeClock.date(4), response.date());
		assertEquals("::text::", response.text());
		assertEquals(BigDecimal.valueOf(123.45), response.amount());
	}

}

