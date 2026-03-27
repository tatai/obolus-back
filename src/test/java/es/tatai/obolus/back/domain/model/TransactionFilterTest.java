package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.FakeClock;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionFilterTest {

	@Test
	void given_from_date_then_store_it() {
		TransactionFilter filter = new TransactionFilter(
			Optional.of(FakeClock.date(2)),
			Optional.empty(),
			Optional.empty()
		);

		assertEquals(Optional.of(FakeClock.date(2)), filter.fromDate());
	}

	@Test
	void given_to_date_then_store_it() {
		TransactionFilter filter = new TransactionFilter(
			Optional.empty(),
			Optional.of(FakeClock.date(102)),
			Optional.empty()
		);

		assertEquals(Optional.of(FakeClock.date(102)), filter.toDate());
	}

	@Test
	void given_description_then_store_it() {
		TransactionFilter filter = new TransactionFilter(
			Optional.empty(),
			Optional.empty(),
			Optional.of("::description::")
		);

		assertEquals(Optional.of("::description::"), filter.description());
	}

}
