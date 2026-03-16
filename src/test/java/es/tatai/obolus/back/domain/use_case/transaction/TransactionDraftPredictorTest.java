package es.tatai.obolus.back.domain.use_case.transaction;

import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.domain.model.CategoryBuilder;
import es.tatai.obolus.back.domain.model.CategoryLabelPrediction;
import es.tatai.obolus.back.domain.model.CategoryPrediction;
import es.tatai.obolus.back.domain.model.MerchantBuilder;
import es.tatai.obolus.back.domain.model.NameLabelPrediction;
import es.tatai.obolus.back.domain.model.NameLabelPredictionResult;
import es.tatai.obolus.back.domain.model.NamePrediction;
import es.tatai.obolus.back.domain.model.NamePredictionResult;
import es.tatai.obolus.back.domain.model.PlaceBuilder;
import es.tatai.obolus.back.domain.model.PlaceLabelPrediction;
import es.tatai.obolus.back.domain.model.PlacePrediction;
import es.tatai.obolus.back.domain.repository.CategoryRepository;
import es.tatai.obolus.back.domain.repository.MerchantRepository;
import es.tatai.obolus.back.domain.repository.PlaceRepository;
import es.tatai.obolus.back.domain.service.PredictionService;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TransactionDraftPredictorTest {

	@Nested
	class Name {

		@InjectMocks
		private TransactionDraftPredictor enricher;

		@Mock
		private PredictionService predictionService;

		@Mock
		private MerchantRepository merchantRepository;

		@Mock
		private PlaceRepository placeRepository;

		@Test
		void given_text_then_request_name_prediction() {
			when(this.predictionService.name(any())).thenReturn(new NameLabelPredictionResult(List.of(), List.of()));

			this.enricher.name("::text::");

			verify(this.predictionService).name("::text::");
		}

		@Test
		void given_name_label_then_request_merchant_lookup() {
			when(this.predictionService.name(any())).thenReturn(new NameLabelPredictionResult(
				List.of(new NameLabelPrediction("::name-label::", BigDecimal.valueOf(0.9))),
				List.of()
			));
			when(this.merchantRepository.findByLabel(any())).thenReturn(Optional.empty());

			this.enricher.name("::text::");

			verify(this.merchantRepository).findByLabel("::name-label::");
		}

		@Test
		void given_name_label_when_merchant_found_then_include_name_prediction() {
			when(this.predictionService.name(any())).thenReturn(new NameLabelPredictionResult(
				List.of(new NameLabelPrediction("::name-label::", BigDecimal.valueOf(0.85))),
				List.of()
			));
			when(this.merchantRepository.findByLabel(any())).thenReturn(Optional.of(new MerchantBuilder().build(3)));

			NamePredictionResult result = this.enricher.name("::text::");

			assertEquals(
				List.of(new NamePrediction(FakeUuid.uuid(3), "::name-label::", BigDecimal.valueOf(0.85))),
				result.names()
			);
		}

		@Test
		void given_name_label_when_merchant_not_found_then_exclude_name_prediction() {
			when(this.predictionService.name(any())).thenReturn(new NameLabelPredictionResult(
				List.of(new NameLabelPrediction("::name-label::", BigDecimal.valueOf(0.7))),
				List.of()
			));

			NamePredictionResult result = this.enricher.name("::text::");

			assertEquals(List.of(), result.names());
		}

		@Test
		void given_place_label_then_request_place_lookup() {
			when(this.predictionService.name(any())).thenReturn(new NameLabelPredictionResult(
				List.of(),
				List.of(new PlaceLabelPrediction("::place-label::", BigDecimal.valueOf(0.8)))
			));
			when(this.placeRepository.findByLabel(any())).thenReturn(Optional.empty());

			this.enricher.name("::text::");

			verify(this.placeRepository).findByLabel("::place-label::");
		}

		@Test
		void given_place_label_when_place_found_then_include_place_prediction() {
			when(this.predictionService.name(any())).thenReturn(new NameLabelPredictionResult(
				List.of(),
				List.of(new PlaceLabelPrediction("::place-label::", BigDecimal.valueOf(0.75)))
			));
			when(this.placeRepository.findByLabel(any())).thenReturn(Optional.of(new PlaceBuilder().build(5)));

			NamePredictionResult result = this.enricher.name("::text::");

			assertEquals(
				List.of(new PlacePrediction(FakeUuid.uuid(5), "::place-label::", BigDecimal.valueOf(0.75))),
				result.places()
			);
		}

		@Test
		void given_place_label_when_place_not_found_then_exclude_place_prediction() {
			when(this.predictionService.name(any())).thenReturn(new NameLabelPredictionResult(
				List.of(),
				List.of(new PlaceLabelPrediction("::place-label::", BigDecimal.valueOf(0.6)))
			));

			NamePredictionResult result = this.enricher.name("::text::");

			assertEquals(List.of(), result.places());
		}

	}

	@Nested
	class Category {

		@InjectMocks
		private TransactionDraftPredictor enricher;

		@Mock
		private PredictionService predictionService;

		@Mock
		private CategoryRepository categoryRepository;

		@Test
		void given_name_prediction_then_request_category_prediction() {
			when(this.predictionService.category(any())).thenReturn(List.of());

			this.enricher.category(new NamePredictionResult(
				List.of(new NamePrediction(FakeUuid.uuid(2), "::name-label::", BigDecimal.valueOf(0.9))),
				List.of()
			));

			verify(this.predictionService).category("::name-label::");
		}

		@Test
		void given_multiple_name_predictions_then_use_highest_confidence() {
			when(this.predictionService.category(any())).thenReturn(List.of());

			this.enricher.category(new NamePredictionResult(
				List.of(
					new NamePrediction(FakeUuid.uuid(4), "::low-confidence::", BigDecimal.valueOf(0.3)),
					new NamePrediction(FakeUuid.uuid(6), "::high-confidence::", BigDecimal.valueOf(0.95))
				),
				List.of()
			));

			verify(this.predictionService).category("::high-confidence::");
		}

		@Test
		void given_category_label_then_request_category_lookup() {
			when(this.predictionService.category(any())).thenReturn(
				List.of(new CategoryLabelPrediction("::category-label::", BigDecimal.valueOf(0.7)))
			);
			when(this.categoryRepository.findByLabel(any())).thenReturn(Optional.empty());

			this.enricher.category(new NamePredictionResult(
				List.of(new NamePrediction(FakeUuid.uuid(3), "::name-label::", BigDecimal.valueOf(0.85))),
				List.of()
			));

			verify(this.categoryRepository).findByLabel("::category-label::");
		}

		@Test
		void given_category_label_when_category_found_then_include_category_prediction() {
			when(this.predictionService.category(any())).thenReturn(
				List.of(new CategoryLabelPrediction("::category-label::", BigDecimal.valueOf(0.55)))
			);
			when(this.categoryRepository.findByLabel(any())).thenReturn(Optional.of(new CategoryBuilder().build(7)));

			List<CategoryPrediction> result = this.enricher.category(new NamePredictionResult(
				List.of(new NamePrediction(FakeUuid.uuid(1), "::name-label::", BigDecimal.valueOf(0.8))),
				List.of()
			));

			assertEquals(
				List.of(new CategoryPrediction(FakeUuid.uuid(7), "::category-label::", BigDecimal.valueOf(0.55))),
				result
			);
		}

		@Test
		void given_category_label_when_category_not_found_then_exclude_category_prediction() {
			when(this.predictionService.category(any())).thenReturn(
				List.of(new CategoryLabelPrediction("::category-label::", BigDecimal.valueOf(0.45)))
			);

			List<CategoryPrediction> result = this.enricher.category(new NamePredictionResult(
				List.of(new NamePrediction(FakeUuid.uuid(8), "::name-label::", BigDecimal.valueOf(0.9))),
				List.of()
			));

			assertEquals(List.of(), result);
		}

		@Test
		void given_empty_name_predictions_then_skip_category_prediction() {
			List<CategoryPrediction> result = this.enricher.category(
				new NamePredictionResult(List.of(), List.of())
			);

			assertEquals(List.of(), result);
		}

	}

}
