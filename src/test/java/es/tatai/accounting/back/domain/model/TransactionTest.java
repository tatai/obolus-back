package es.tatai.accounting.back.domain.model;

import es.tatai.accounting.back.FakeClock;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class TransactionTest {

	@Test
	void given_values_then_return_them() {
		Transaction transaction = new Transaction(
			FakeClock.date(4),
			"::text::",
			BigDecimal.valueOf(123.45)
		);

		assertEquals(FakeClock.date(4), transaction.date());
		assertEquals("::text::", transaction.text());
		assertEquals(BigDecimal.valueOf(123.45), transaction.amount());
	}

}

