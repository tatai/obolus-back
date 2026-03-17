package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.FakeClock;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class TransactionDraftTest {

	@Test
	void given_values_then_return_them() {
		TransactionDraft transactionDraft = new TransactionDraft(
			Optional.of(FakeClock.date(4)),
			Optional.of("::text::"),
			Optional.of(BigDecimal.valueOf(123.45))
		);

		assertEquals(Optional.of(FakeClock.date(4)), transactionDraft.date());
		assertEquals(Optional.of("::text::"), transactionDraft.text());
		assertEquals(Optional.of(BigDecimal.valueOf(123.45)), transactionDraft.amount());
	}

	@Test
	void given_all_values_then_it_has_valid_data() {
		assertTrue(
			new TransactionDraft(
				Optional.of(FakeClock.date(1)),
				Optional.of("::value::"),
				Optional.of(BigDecimal.valueOf(4.90))
			).hasValidValues()
		);
	}

	@Test
	void given_values_when_one_is_missing_then_it_hasnt_got_valid_data() {
		assertFalse(
			new TransactionDraft(
				Optional.empty(),
				Optional.of("::value::"),
				Optional.of(BigDecimal.valueOf(4.58))
			).hasValidValues()
		);
		assertFalse(
			new TransactionDraft(
				Optional.of(FakeClock.date(8)),
				Optional.empty(),
				Optional.of(BigDecimal.valueOf(7.58))
			).hasValidValues()
		);
		assertFalse(
			new TransactionDraft(
				Optional.of(FakeClock.date(4)),
				Optional.of("::value::"),
				Optional.empty()
			).hasValidValues()
		);
	}

}

