package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.FakeClock;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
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
			Optional.of(BigDecimal.valueOf(150.00))
		);

		assertEquals(Optional.of(FakeClock.date(2)), filter.fromDate());
		assertEquals(Optional.of(FakeClock.date(102)), filter.toDate());
		assertEquals(Optional.of("::description::"), filter.description());
		assertEquals(Optional.of(BigDecimal.valueOf(25.50)), filter.minAmount());
		assertEquals(Optional.of(BigDecimal.valueOf(150.00)), filter.maxAmount());
	}

}
