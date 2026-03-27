package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionFilterTest {

	@Test
	void given_all_fields_then_store_them() {
		TransactionFilter filter = new TransactionFilter(
			Optional.of(FakeClock.date(2)),
			Optional.of(FakeClock.date(102)),
			Optional.of("::description::"),
			Optional.of(BigDecimal.valueOf(25.50)),
			Optional.of(BigDecimal.valueOf(150.00)),
			Optional.of(List.of(FakeUuid.uuid(4), FakeUuid.uuid(9))),
			Optional.of(List.of(FakeUuid.uuid(5), FakeUuid.uuid(7))),
			Optional.of(List.of(FakeUuid.uuid(6), FakeUuid.uuid(8))),
			Optional.of(List.of(FakeUuid.uuid(11), FakeUuid.uuid(13))),
			Optional.of("::comment::")
		);

		assertEquals(Optional.of(FakeClock.date(2)), filter.fromDate());
		assertEquals(Optional.of(FakeClock.date(102)), filter.toDate());
		assertEquals(Optional.of("::description::"), filter.description());
		assertEquals(Optional.of(BigDecimal.valueOf(25.50)), filter.minAmount());
		assertEquals(Optional.of(BigDecimal.valueOf(150.00)), filter.maxAmount());
		assertEquals(Optional.of(List.of(FakeUuid.uuid(4), FakeUuid.uuid(9))), filter.merchantIds());
		assertEquals(Optional.of(List.of(FakeUuid.uuid(5), FakeUuid.uuid(7))), filter.placeIds());
		assertEquals(Optional.of(List.of(FakeUuid.uuid(6), FakeUuid.uuid(8))), filter.categoryIds());
		assertEquals(Optional.of(List.of(FakeUuid.uuid(11), FakeUuid.uuid(13))), filter.productIds());
		assertEquals(Optional.of("::comment::"), filter.comment());
	}

}
