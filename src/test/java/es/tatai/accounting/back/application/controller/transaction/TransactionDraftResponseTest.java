package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.FakeClock;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@ExtendWith(MockitoExtension.class)
class TransactionDraftResponseTest {

	@Test
	void given_values_then_return_them() {
		TransactionDraftResponse response = new TransactionDraftResponse()
			.setDate(FakeClock.date(4))
			.setText("::text::")
			.setAmount(BigDecimal.valueOf(123.45))
			.setNamePrediction(new PredictedNameResultResponseBuilder().build(3))
			.setCategoryPredictions(new PredictedCategoryResponseBuilder().buildList(2));

		assertEquals(FakeClock.date(4), response.getDate());
		assertEquals("::text::", response.getText());
		assertEquals(BigDecimal.valueOf(123.45), response.getAmount());
		assertEquals(new PredictedNameResultResponseBuilder().build(3), response.getNamePrediction());
		assertEquals(new PredictedCategoryResponseBuilder().buildList(2), response.getCategoryPredictions());
	}

	@Test
	void given_values_when_optional_are_not_set_then_return_empty() {
		TransactionDraftResponse response = new TransactionResponseBuilder().build(5)
			.setDate(null)
			.setText(null)
			.setAmount(null)
			.setNamePrediction(null)
			.setCategoryPredictions(null);

		assertNull(response.getDate());
		assertNull(response.getText());
		assertNull(response.getAmount());
		assertNull(response.getNamePrediction());
		assertNull(response.getCategoryPredictions());
	}

}

