package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.FakeClock;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class TransactionDraftPredictionTest {

	@Test
	void given_values_then_return_them() {
		TransactionDraftPrediction prediction = new TransactionDraftPrediction(
			Optional.of(FakeClock.date(3)),
			Optional.of("::text::"),
			Optional.of(BigDecimal.valueOf(123.45)),
			new NamePredictionResultBuilder().build(5),
			new CategoryPredictionBuilder().buildList(4),
			true
		);

		assertEquals(Optional.of(FakeClock.date(3)), prediction.date());
		assertEquals(Optional.of("::text::"), prediction.text());
		assertEquals(Optional.of(BigDecimal.valueOf(123.45)), prediction.amount());
		assertEquals(new NamePredictionResultBuilder().build(5), prediction.namePrediction());
		assertEquals(new CategoryPredictionBuilder().buildList(4), prediction.categoryPredictions());
		assertEquals(true, prediction.foundSimilar());
	}

}
