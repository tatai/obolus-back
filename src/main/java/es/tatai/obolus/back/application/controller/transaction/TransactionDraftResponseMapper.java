package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.domain.model.CategoryPrediction;
import es.tatai.obolus.back.domain.model.NamePrediction;
import es.tatai.obolus.back.domain.model.PlacePrediction;
import es.tatai.obolus.back.domain.model.TransactionDraftPrediction;

import java.util.List;

public class TransactionDraftResponseMapper {

	public TransactionDraftResponse map(TransactionDraftPrediction transactionDraftPrediction) {
		TransactionDraftResponse response = new TransactionDraftResponse();

		transactionDraftPrediction.date().ifPresent(response::setDate);
		transactionDraftPrediction.text().ifPresent(response::setText);
		transactionDraftPrediction.amount().ifPresent(response::setAmount);

		List<PredictedNameResponse> names = transactionDraftPrediction.namePrediction().names().stream()
			.map((NamePrediction namePrediction) -> new PredictedNameResponse(
				namePrediction.id(),
				namePrediction.confidence()
			))
			.toList();
		List<PredictedPlaceResponse> places = transactionDraftPrediction.namePrediction().places().stream()
			.map((PlacePrediction placePrediction) -> new PredictedPlaceResponse(
				placePrediction.id(),
				placePrediction.confidence()
			))
			.toList();
		response.setNamePrediction(new PredictedNameResultResponse(names, places));

		List<PredictedCategoryResponse> categories = transactionDraftPrediction.categoryPredictions().stream()
			.map((CategoryPrediction categoryPrediction) -> new PredictedCategoryResponse(
				categoryPrediction.id(),
				categoryPrediction.confidence()
			))
			.toList();
		response.setCategoryPredictions(categories);
		response.setDuplicationWarning(transactionDraftPrediction.foundSimilar());

		return response;
	}

}
