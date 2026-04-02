package es.tatai.obolus.back.domain.use_case.transaction;

import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.domain.model.Category;
import es.tatai.obolus.back.domain.model.CategoryGroupBuilder;
import es.tatai.obolus.back.domain.model.CategoryTrainingSample;
import es.tatai.obolus.back.domain.model.Merchant;
import es.tatai.obolus.back.domain.model.NameTrainingSample;
import es.tatai.obolus.back.domain.model.Place;
import es.tatai.obolus.back.domain.model.TrainModelsResult;
import es.tatai.obolus.back.domain.model.TransactionCategoryGroup;
import es.tatai.obolus.back.domain.model.TransactionNameGroup;
import es.tatai.obolus.back.domain.repository.CategoryRepository;
import es.tatai.obolus.back.domain.repository.MerchantRepository;
import es.tatai.obolus.back.domain.repository.PlaceRepository;
import es.tatai.obolus.back.domain.repository.TransactionRepository;
import es.tatai.obolus.back.domain.service.PredictionService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TrainModelsUseCaseTest {

	@InjectMocks
	private TrainModelsUseCase useCase;

	@Mock
	private TransactionRepository transactionRepository;

	@Mock
	private MerchantRepository merchantRepository;

	@Mock
	private PlaceRepository placeRepository;

	@Mock
	private CategoryRepository categoryRepository;

	@Mock
	private PredictionService predictionService;

	@Test
	void given_model_training_then_load_all_merchants() {
		this.useCase.execute();

		verify(this.merchantRepository).findAll();
	}

	@Test
	void given_model_training_then_load_all_places() {
		this.useCase.execute();

		verify(this.placeRepository).findAll();
	}

	@Test
	void given_model_training_then_load_all_categories() {
		this.useCase.execute();

		verify(this.categoryRepository).findAll();
	}

	@Test
	void given_name_groups_then_train_name_with_mapped_samples() {
		when(this.merchantRepository.findAll()).thenReturn(List.of(
			new Merchant(FakeUuid.uuid(3), "::name::", "::merchant-a-label::", FakeClock.dateTime(1)),
			new Merchant(FakeUuid.uuid(8), "::name::", "::merchant-b-label::", FakeClock.dateTime(2))
		));
		when(this.placeRepository.findAll()).thenReturn(List.of(
			new Place(FakeUuid.uuid(5), "::name::", "::place-label::", FakeClock.dateTime(4))
		));
		when(this.transactionRepository.findTrainingNames()).thenReturn(List.of(
			new TransactionNameGroup("::text-1::", FakeUuid.uuid(3), Optional.of(FakeUuid.uuid(5))),
			new TransactionNameGroup("::text-2::", FakeUuid.uuid(8), Optional.of(FakeUuid.uuid(5)))
		));

		this.useCase.execute();

		verify(this.predictionService).trainName(List.of(
			new NameTrainingSample("::text-1::", "::merchant-a-label::", Optional.of("::place-label::")),
			new NameTrainingSample("::text-2::", "::merchant-b-label::", Optional.of("::place-label::"))
		));
	}

	@Test
	void given_category_groups_then_train_category_with_mapped_samples() {
		when(this.merchantRepository.findAll()).thenReturn(List.of(
			new Merchant(FakeUuid.uuid(6), "::name::", "::merchant-label::", FakeClock.dateTime(3))
		));
		when(this.categoryRepository.findAll()).thenReturn(List.of(
			new Category(
				FakeUuid.uuid(9),
				"::name::",
				"::category-a-label::",
				new CategoryGroupBuilder().build(1),
				true,
				FakeClock.dateTime(5)
			),
			new Category(
				FakeUuid.uuid(11),
				"::name::",
				"::category-b-label::",
				new CategoryGroupBuilder().build(2),
				false,
				FakeClock.dateTime(7)
			)
		));
		when(this.transactionRepository.findTrainingCategories()).thenReturn(List.of(
			new TransactionCategoryGroup(FakeUuid.uuid(6), FakeUuid.uuid(9)),
			new TransactionCategoryGroup(FakeUuid.uuid(6), FakeUuid.uuid(11))
		));

		this.useCase.execute();

		verify(this.predictionService).trainCategory(List.of(
			new CategoryTrainingSample("::merchant-label::", "::category-a-label::"),
			new CategoryTrainingSample("::merchant-label::", "::category-b-label::")
		));
	}

	@Test
	void given_name_group_without_place_then_name_sample_has_empty_place() {
		when(this.merchantRepository.findAll()).thenReturn(List.of(
			new Merchant(FakeUuid.uuid(4), "::name::", "::merchant-label::", FakeClock.dateTime(6))
		));
		when(this.transactionRepository.findTrainingNames()).thenReturn(List.of(
			new TransactionNameGroup("::text::", FakeUuid.uuid(4), Optional.empty())
		));

		this.useCase.execute();

		verify(this.predictionService).trainName(List.of(
			new NameTrainingSample("::text::", "::merchant-label::", Optional.empty())
		));
	}

	@Test
	void given_training_results_then_return_samples_counts() {
		when(this.predictionService.trainName(any())).thenReturn(14);
		when(this.predictionService.trainCategory(any())).thenReturn(8);

		TrainModelsResult result = this.useCase.execute();

		assertEquals(new TrainModelsResult(14, 8), result);
	}

}
