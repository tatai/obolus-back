package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.FakeClock;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionDateFilterTest {

	@Test
	void given_from_date_then_store_it() {
		TransactionDateFilter filter = new TransactionDateFilter(
			Optional.of(FakeClock.date(2)),
			Optional.empty()
		);

		assertEquals(Optional.of(FakeClock.date(2)), filter.fromDate());
	}

	@Test
	void given_to_date_then_store_it() {
		TransactionDateFilter filter = new TransactionDateFilter(
			Optional.empty(),
			Optional.of(FakeClock.date(102))
		);

		assertEquals(Optional.of(FakeClock.date(102)), filter.toDate());
	}

}
