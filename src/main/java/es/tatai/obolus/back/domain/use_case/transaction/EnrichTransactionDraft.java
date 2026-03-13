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
import es.tatai.obolus.back.domain.model.TransactionDraft;
import es.tatai.obolus.back.domain.model.TransactionDraftPrediction;
import es.tatai.obolus.back.domain.repository.CategoryRepository;
import es.tatai.obolus.back.domain.repository.MerchantRepository;
import es.tatai.obolus.back.domain.repository.PlaceRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class EnrichTransactionDraft {

	private final MerchantRepository merchantRepository;
	private final PlaceRepository placeRepository;
	private final CategoryRepository categoryRepository;

	public TransactionDraftPrediction enrich(
		TransactionDraft draft,
		NameLabelPredictionResult nameLabelResult,
		List<CategoryLabelPrediction> categoryLabelPredictions
	) {
		List<NamePrediction> names = nameLabelResult.names().stream()
			.flatMap((NameLabelPrediction nameLabelPrediction) ->
				this.merchantRepository.findByLabel(nameLabelPrediction.label())
					.map((Merchant merchant) -> new NamePrediction(merchant.id(), nameLabelPrediction.label(), nameLabelPrediction.confidence()))
					.stream()
			)
			.toList();

		List<PlacePrediction> places = nameLabelResult.places().stream()
			.flatMap((PlaceLabelPrediction placeLabelPrediction) ->
				this.placeRepository.findByLabel(placeLabelPrediction.label())
					.map((Place place) -> new PlacePrediction(place.id(), placeLabelPrediction.label(), placeLabelPrediction.confidence()))
					.stream()
			)
			.toList();

		List<CategoryPrediction> categories = categoryLabelPredictions.stream()
			.flatMap((CategoryLabelPrediction categoryLabelPrediction) ->
				this.categoryRepository.findByLabel(categoryLabelPrediction.label())
					.map((Category category) -> new CategoryPrediction(category.id(), categoryLabelPrediction.label(), categoryLabelPrediction.confidence()))
					.stream()
			)
			.toList();

		return new TransactionDraftPrediction(
			draft.date(),
			draft.text(),
			draft.amount(),
			new NamePredictionResult(names, places),
			categories
		);
	}

}
