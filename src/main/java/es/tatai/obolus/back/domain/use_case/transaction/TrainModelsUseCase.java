package es.tatai.obolus.back.domain.use_case.transaction;

import es.tatai.obolus.back.domain.model.Category;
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
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class TrainModelsUseCase {

	private final TransactionRepository transactionRepository;
	private final MerchantRepository merchantRepository;
	private final PlaceRepository placeRepository;
	private final CategoryRepository categoryRepository;
	private final PredictionService predictionService;

	public TrainModelsResult execute() {
		Map<UUID, String> merchantLabels = this.merchantRepository.findAll().stream()
			.collect(Collectors.toMap(Merchant::id, Merchant::label));
		Map<UUID, String> placeLabels = this.placeRepository.findAll().stream()
			.collect(Collectors.toMap(Place::id, Place::label));
		Map<UUID, String> categoryLabels = this.categoryRepository.findAll().stream()
			.collect(Collectors.toMap(Category::id, Category::label));

		List<NameTrainingSample> nameSamples = this.transactionRepository.findTrainingNames().stream()
			.map((TransactionNameGroup group) -> new NameTrainingSample(
				group.text(),
				merchantLabels.get(group.merchantId()),
				group.placeId().map(placeLabels::get)
			))
			.toList();

		List<CategoryTrainingSample> categorySamples = this.transactionRepository.findTrainingCategories().stream()
			.map((TransactionCategoryGroup group) -> new CategoryTrainingSample(
				merchantLabels.get(group.merchantId()),
				categoryLabels.get(group.categoryId())
			))
			.toList();

		int nameSamplesCount = this.predictionService.trainName(nameSamples);
		int categorySamplesCount = this.predictionService.trainCategory(categorySamples);

		return new TrainModelsResult(nameSamplesCount, categorySamplesCount);
	}

}
