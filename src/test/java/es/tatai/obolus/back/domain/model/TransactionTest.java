package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionTest {

	@Test
	void given_input_then_store_values() {
		Transaction transaction = new Transaction(
			FakeUuid.uuid(1),
			FakeClock.date(2),
			"::text::",
			BigDecimal.valueOf(99.50),
			FakeUuid.uuid(3),
			Optional.of(FakeUuid.uuid(4)),
			FakeUuid.uuid(5),
			FakeUuid.uuid(6),
			"::hash::",
			FakeClock.dateTime(7),
			Optional.of("::comment::")
		);

		assertEquals(FakeUuid.uuid(1), transaction.id());
		assertEquals(FakeClock.date(2), transaction.date());
		assertEquals("::text::", transaction.text());
		assertEquals(BigDecimal.valueOf(99.50), transaction.amount());
		assertEquals(FakeUuid.uuid(3), transaction.merchantId());
		assertEquals(Optional.of(FakeUuid.uuid(4)), transaction.placeId());
		assertEquals(FakeUuid.uuid(5), transaction.productId());
		assertEquals(FakeUuid.uuid(6), transaction.categoryId());
		assertEquals("::hash::", transaction.hash());
		assertEquals(FakeClock.dateTime(7), transaction.createdAt());
		assertEquals(Optional.of("::comment::"), transaction.comment());
	}

}
