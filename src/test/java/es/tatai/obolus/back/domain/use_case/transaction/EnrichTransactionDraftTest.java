package es.tatai.obolus.back.domain.use_case.transaction;

import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.domain.model.CategoryBuilder;
import es.tatai.obolus.back.domain.model.CategoryLabelPrediction;
import es.tatai.obolus.back.domain.model.CategoryPrediction;
import es.tatai.obolus.back.domain.model.MerchantBuilder;
import es.tatai.obolus.back.domain.model.NameLabelPrediction;
import es.tatai.obolus.back.domain.model.NameLabelPredictionResult;
import es.tatai.obolus.back.domain.model.NamePrediction;
import es.tatai.obolus.back.domain.model.PlaceBuilder;
import es.tatai.obolus.back.domain.model.PlaceLabelPrediction;
import es.tatai.obolus.back.domain.model.PlacePrediction;
import es.tatai.obolus.back.domain.model.TransactionDraft;
import es.tatai.obolus.back.domain.model.TransactionDraftPrediction;
import es.tatai.obolus.back.domain.repository.CategoryRepository;
import es.tatai.obolus.back.domain.repository.MerchantRepository;
import es.tatai.obolus.back.domain.repository.PlaceRepository;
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
class EnrichTransactionDraftTest {

	@InjectMocks
	private EnrichTransactionDraft enrichTransactionDraft;

	@Mock
	private MerchantRepository merchantRepository;

	@Mock
	private PlaceRepository placeRepository;

	@Mock
	private CategoryRepository categoryRepository;

	@Test
	void given_name_label_then_request_merchant_lookup() {
		when(this.merchantRepository.findByLabel(any())).thenReturn(Optional.empty());

		this.enrichTransactionDraft.enrich(
			new TransactionDraft(Optional.empty(), Optional.empty(), Optional.empty()),
			new NameLabelPredictionResult(
				List.of(new NameLabelPrediction("::name-label::", BigDecimal.valueOf(0.9))),
				List.of()
			),
			List.of()
		);

		verify(this.merchantRepository).findByLabel("::name-label::");
	}

	@Test
	void given_name_label_when_merchant_found_then_return_name_prediction() {
		when(this.merchantRepository.findByLabel(any())).thenReturn(Optional.of(new MerchantBuilder().build(3)));

		TransactionDraftPrediction result = this.enrichTransactionDraft.enrich(
			new TransactionDraft(Optional.empty(), Optional.empty(), Optional.empty()),
			new NameLabelPredictionResult(
				List.of(new NameLabelPrediction("::name-label::", BigDecimal.valueOf(0.85))),
				List.of()
			),
			List.of()
		);

		assertEquals(
			List.of(new NamePrediction(FakeUuid.uuid(3), "::name-label::", BigDecimal.valueOf(0.85))),
			result.namePrediction().names()
		);
	}

	@Test
	void given_name_label_when_merchant_not_found_then_exclude_name_prediction() {
		TransactionDraftPrediction result = this.enrichTransactionDraft.enrich(
			new TransactionDraft(Optional.empty(), Optional.empty(), Optional.empty()),
			new NameLabelPredictionResult(
				List.of(new NameLabelPrediction("::name-label::", BigDecimal.valueOf(0.7))),
				List.of()
			),
			List.of()
		);

		assertEquals(List.of(), result.namePrediction().names());
	}

	@Test
	void given_place_label_then_request_place_lookup() {
		when(this.placeRepository.findByLabel(any())).thenReturn(Optional.empty());

		this.enrichTransactionDraft.enrich(
			new TransactionDraft(Optional.empty(), Optional.empty(), Optional.empty()),
			new NameLabelPredictionResult(
				List.of(),
				List.of(new PlaceLabelPrediction("::place-label::", BigDecimal.valueOf(0.8)))
			),
			List.of()
		);

		verify(this.placeRepository).findByLabel("::place-label::");
	}

	@Test
	void given_place_label_when_place_found_then_return_place_prediction() {
		when(this.placeRepository.findByLabel(any())).thenReturn(Optional.of(new PlaceBuilder().build(5)));

		TransactionDraftPrediction result = this.enrichTransactionDraft.enrich(
			new TransactionDraft(Optional.empty(), Optional.empty(), Optional.empty()),
			new NameLabelPredictionResult(
				List.of(),
				List.of(new PlaceLabelPrediction("::place-label::", BigDecimal.valueOf(0.75)))
			),
			List.of()
		);

		assertEquals(
			List.of(new PlacePrediction(FakeUuid.uuid(5), "::place-label::", BigDecimal.valueOf(0.75))),
			result.namePrediction().places()
		);
	}

	@Test
	void given_place_label_when_place_not_found_then_exclude_place_prediction() {
		TransactionDraftPrediction result = this.enrichTransactionDraft.enrich(
			new TransactionDraft(Optional.empty(), Optional.empty(), Optional.empty()),
			new NameLabelPredictionResult(
				List.of(),
				List.of(new PlaceLabelPrediction("::place-label::", BigDecimal.valueOf(0.6)))
			),
			List.of()
		);

		assertEquals(List.of(), result.namePrediction().places());
	}

	@Test
	void given_category_label_then_request_category_lookup() {
		when(this.categoryRepository.findByLabel(any())).thenReturn(Optional.empty());

		this.enrichTransactionDraft.enrich(
			new TransactionDraft(Optional.empty(), Optional.empty(), Optional.empty()),
			new NameLabelPredictionResult(List.of(), List.of()),
			List.of(new CategoryLabelPrediction("::category-label::", BigDecimal.valueOf(0.65)))
		);

		verify(this.categoryRepository).findByLabel("::category-label::");
	}

	@Test
	void given_category_label_when_category_found_then_return_category_prediction() {
		when(this.categoryRepository.findByLabel(any())).thenReturn(Optional.of(new CategoryBuilder().build(7)));

		TransactionDraftPrediction result = this.enrichTransactionDraft.enrich(
			new TransactionDraft(Optional.empty(), Optional.empty(), Optional.empty()),
			new NameLabelPredictionResult(List.of(), List.of()),
			List.of(new CategoryLabelPrediction("::category-label::", BigDecimal.valueOf(0.55)))
		);

		assertEquals(
			List.of(new CategoryPrediction(FakeUuid.uuid(7), "::category-label::", BigDecimal.valueOf(0.55))),
			result.categoryPredictions()
		);
	}

	@Test
	void given_category_label_when_category_not_found_then_exclude_category_prediction() {
		TransactionDraftPrediction result = this.enrichTransactionDraft.enrich(
			new TransactionDraft(Optional.empty(), Optional.empty(), Optional.empty()),
			new NameLabelPredictionResult(List.of(), List.of()),
			List.of(new CategoryLabelPrediction("::category-label::", BigDecimal.valueOf(0.45)))
		);

		assertEquals(List.of(), result.categoryPredictions());
	}

	@Test
	void given_draft_fields_then_preserve_them() {
		TransactionDraftPrediction result = this.enrichTransactionDraft.enrich(
			new TransactionDraft(
				Optional.of(FakeClock.date(4)),
				Optional.of("::text::"),
				Optional.of(BigDecimal.valueOf(88.50))
			),
			new NameLabelPredictionResult(List.of(), List.of()),
			List.of()
		);

		assertEquals(Optional.of(FakeClock.date(4)), result.date());
		assertEquals(Optional.of("::text::"), result.text());
		assertEquals(Optional.of(BigDecimal.valueOf(88.50)), result.amount());
	}

}
