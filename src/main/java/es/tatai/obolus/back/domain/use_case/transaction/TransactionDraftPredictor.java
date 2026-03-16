package es.tatai.obolus.back.domain.use_case.transaction;

import es.tatai.obolus.back.domain.model.Category;
import es.tatai.obolus.back.domain.model.CategoryLabelPrediction;
import es.tatai.obolus.back.domain.model.CategoryPrediction;
import es.tatai.obolus.back.domain.model.Merchant;
import es.tatai.obolus.back.domain.model.NameLabelPrediction;
import es.tatai.obolus.back.domain.model.NameLabelPredictionResult;
import es.tatai.obolus.back.domain.model.NamePrediction;
import es.tatai.obolus.back.domain.model.NamePredictionResult;
import es.tatai.obolus.back.domain.model.Place;
import es.tatai.obolus.back.domain.model.PlaceLabelPrediction;
import es.tatai.obolus.back.domain.model.PlacePrediction;
import es.tatai.obolus.back.domain.repository.CategoryRepository;
import es.tatai.obolus.back.domain.repository.MerchantRepository;
import es.tatai.obolus.back.domain.repository.PlaceRepository;
import es.tatai.obolus.back.domain.service.PredictionService;
import lombok.RequiredArgsConstructor;

import java.util.Comparator;
import java.util.List;

@RequiredArgsConstructor
public class TransactionDraftPredictor {

	private final PredictionService predictionService;
	private final MerchantRepository merchantRepository;
	private final PlaceRepository placeRepository;
	private final CategoryRepository categoryRepository;

	public NamePredictionResult name(String text) {
		NameLabelPredictionResult labelResult = this.predictionService.name(text);

		List<NamePrediction> names = labelResult.names().stream()
			.flatMap((NameLabelPrediction nameLabelPrediction) ->
				this.merchantRepository.findByLabel(nameLabelPrediction.label())
					.map((Merchant merchant) -> new NamePrediction(
						merchant.id(),
						nameLabelPrediction.label(),
						nameLabelPrediction.confidence()
					))
					.stream()
			)
			.toList();

		List<PlacePrediction> places = labelResult.places().stream()
			.flatMap((PlaceLabelPrediction placeLabelPrediction) ->
				this.placeRepository.findByLabel(placeLabelPrediction.label())
					.map((Place place) -> new PlacePrediction(
						place.id(),
						placeLabelPrediction.label(),
						placeLabelPrediction.confidence()
					))
					.stream()
			)
			.toList();

		return new NamePredictionResult(names, places);
	}

	public List<CategoryPrediction> category(NamePredictionResult namePrediction) {
		if(namePrediction.names().isEmpty()) {
			return List.of();
		}
		String label = namePrediction.names().stream()
			.max(Comparator.comparing(NamePrediction::confidence))
			.get()
			.label();
		return this.predictionService.category(label).stream()
			.flatMap((CategoryLabelPrediction categoryLabelPrediction) ->
				this.categoryRepository.findByLabel(categoryLabelPrediction.label())
					.map((Category category) -> new CategoryPrediction(
						category.id(),
						categoryLabelPrediction.label(),
						categoryLabelPrediction.confidence()
					))
					.stream()
			)
			.toList();
	}

}
