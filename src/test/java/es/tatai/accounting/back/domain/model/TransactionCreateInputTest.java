package es.tatai.accounting.back.domain.model;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionCreateInputTest {

	@Test
	void given_input_then_store_values() {
		TransactionCreateInput input = new TransactionCreateInput(
			FakeClock.date(1),
			"::text::",
			BigDecimal.valueOf(42.50),
			FakeUuid.uuid(2),
			Optional.of(FakeUuid.uuid(3)),
			FakeUuid.uuid(4),
			FakeUuid.uuid(5)
		);

		assertEquals(FakeClock.date(1), input.date());
		assertEquals("::text::", input.text());
		assertEquals(BigDecimal.valueOf(42.50), input.amount());
		assertEquals(FakeUuid.uuid(2), input.merchantId());
		assertEquals(Optional.of(FakeUuid.uuid(3)), input.placeId());
		assertEquals(FakeUuid.uuid(4), input.productId());
		assertEquals(FakeUuid.uuid(5), input.categoryId());
	}

}
