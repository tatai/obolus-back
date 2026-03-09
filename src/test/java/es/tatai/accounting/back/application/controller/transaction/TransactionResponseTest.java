package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionResponseTest {

	@Test
	void given_input_then_store_values() {
		TransactionResponse response = new TransactionResponse(
			FakeUuid.uuid(1),
			FakeClock.date(2),
			"::text::",
			BigDecimal.valueOf(99.50),
			FakeUuid.uuid(3),
			Optional.of(FakeUuid.uuid(4)),
			FakeUuid.uuid(5),
			FakeUuid.uuid(6),
			"::hash::",
			FakeClock.dateTime(7)
		);

		assertEquals(FakeUuid.uuid(1), response.id());
		assertEquals(FakeClock.date(2), response.date());
		assertEquals("::text::", response.text());
		assertEquals(BigDecimal.valueOf(99.50), response.amount());
		assertEquals(FakeUuid.uuid(3), response.merchantId());
		assertEquals(Optional.of(FakeUuid.uuid(4)), response.placeId());
		assertEquals(FakeUuid.uuid(5), response.productId());
		assertEquals(FakeUuid.uuid(6), response.categoryId());
		assertEquals("::hash::", response.hash());
		assertEquals(FakeClock.dateTime(7), response.createdAt());
	}

}
