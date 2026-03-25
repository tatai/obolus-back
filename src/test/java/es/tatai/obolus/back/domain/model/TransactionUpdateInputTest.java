package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionUpdateInputTest {

	@Test
	void given_input_then_store_values() {
		TransactionUpdateInput input = new TransactionUpdateInput(
			FakeClock.date(3),
			"::text::",
			BigDecimal.valueOf(99.75),
			FakeUuid.uuid(6),
			Optional.of(FakeUuid.uuid(7)),
			FakeUuid.uuid(8),
			FakeUuid.uuid(9),
			Optional.of("::comment::")
		);

		assertEquals(FakeClock.date(3), input.date());
		assertEquals("::text::", input.text());
		assertEquals(BigDecimal.valueOf(99.75), input.amount());
		assertEquals(FakeUuid.uuid(6), input.merchantId());
		assertEquals(Optional.of(FakeUuid.uuid(7)), input.placeId());
		assertEquals(FakeUuid.uuid(8), input.productId());
		assertEquals(FakeUuid.uuid(9), input.categoryId());
		assertEquals(Optional.of("::comment::"), input.comment());
	}

}
