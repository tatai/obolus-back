package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.domain.model.TransactionDraftPrediction;

import java.util.List;

public class TransactionDraftResponseMapper {

	public TransactionDraftResponse map(TransactionDraftPrediction transactionDraftPrediction) {
		TransactionDraftResponse response = new TransactionDraftResponse();

		transactionDraftPrediction.date().ifPresent(response::setDate);
		transactionDraftPrediction.text().ifPresent(response::setText);
		transactionDraftPrediction.amount().ifPresent(response::setAmount);

		List<PredictedNameResponse> names = transactionDraftPrediction.namePrediction().names().stream()
			.map(n -> new PredictedNameResponse(n.label(), n.confidence()))
			.toList();
		List<PredictedPlaceResponse> places = transactionDraftPrediction.namePrediction().places().stream()
			.map(p -> new PredictedPlaceResponse(p.label(), p.confidence()))
			.toList();
		response.setNamePrediction(new PredictedNameResultResponse(names, places));

		List<PredictedCategoryResponse> categories = transactionDraftPrediction.categoryPredictions().stream()
			.map(c -> new PredictedCategoryResponse(c.label(), c.confidence()))
			.toList();
		response.setCategoryPredictions(categories);

		return response;
	}

}
