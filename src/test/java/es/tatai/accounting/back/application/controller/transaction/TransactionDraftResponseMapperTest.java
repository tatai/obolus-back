package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.domain.model.CategoryPrediction;
import es.tatai.accounting.back.domain.model.NamePrediction;
import es.tatai.accounting.back.domain.model.NamePredictionResult;
import es.tatai.accounting.back.domain.model.PlacePrediction;
import es.tatai.accounting.back.domain.model.TransactionDraftPrediction;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@ExtendWith(MockitoExtension.class)
class TransactionDraftResponseMapperTest {

	@InjectMocks
	private TransactionDraftResponseMapper mapper;

	@Test
	void given_input_then_map_values() {
		TransactionDraftResponse response = this.mapper.map(
			new TransactionDraftPrediction(
				Optional.of(FakeClock.date(7)),
				Optional.of("::text::"),
				Optional.of(BigDecimal.valueOf(123.45)),
				new NamePredictionResult(
					List.of(new NamePrediction("::name-label::", BigDecimal.valueOf(0.9))),
					List.of(new PlacePrediction("::place-label::", BigDecimal.valueOf(0.8)))
				),
				List.of(new CategoryPrediction("::category-label::", BigDecimal.valueOf(0.7)))
			)
		);

		assertEquals(FakeClock.date(7), response.getDate());
		assertEquals("::text::", response.getText());
		assertEquals(BigDecimal.valueOf(123.45), response.getAmount());
		assertEquals(
			new PredictedNameResultResponse(
				List.of(new PredictedNameResponse("::name-label::", BigDecimal.valueOf(0.9))),
				List.of(new PredictedPlaceResponse("::place-label::", BigDecimal.valueOf(0.8)))
			),
			response.getNamePrediction()
		);
		assertEquals(
			List.of(new PredictedCategoryResponse("::category-label::", BigDecimal.valueOf(0.7))),
			response.getCategoryPredictions()
		);
	}

	@Test
	void given_input_when_optional_values_are_not_given_then_return_null() {
		TransactionDraftResponse response = this.mapper.map(
			new TransactionDraftPrediction(
				Optional.empty(),
				Optional.empty(),
				Optional.empty(),
				new NamePredictionResult(List.of(), List.of()),
				List.of()
			)
		);

		assertNull(response.getDate());
		assertNull(response.getText());
		assertNull(response.getAmount());
	}

}
