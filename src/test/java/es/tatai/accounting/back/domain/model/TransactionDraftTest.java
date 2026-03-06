package es.tatai.accounting.back.domain.model;

import es.tatai.accounting.back.FakeClock;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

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

}

