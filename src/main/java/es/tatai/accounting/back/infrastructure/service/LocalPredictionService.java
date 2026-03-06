package es.tatai.accounting.back.infrastructure.service;

import es.tatai.accounting.back.domain.model.CategoryPrediction;
import es.tatai.accounting.back.domain.model.NamePrediction;
import es.tatai.accounting.back.domain.model.NamePredictionResult;
import es.tatai.accounting.back.domain.model.PlacePrediction;
import es.tatai.accounting.back.domain.service.PredictionService;
import es.tatai.accounting.back.infrastructure.api.CategoryPredictionResponse;
import es.tatai.accounting.back.infrastructure.api.NamePredictionResponse;
import es.tatai.accounting.back.infrastructure.api.PlacePredictionResponse;
import es.tatai.accounting.back.infrastructure.api.PredictCategoryPayload;
import es.tatai.accounting.back.infrastructure.api.PredictCategoryResponse;
import es.tatai.accounting.back.infrastructure.api.PredictNamePayload;
import es.tatai.accounting.back.infrastructure.api.PredictNameResponse;
import es.tatai.accounting.back.infrastructure.api.PredictionApi;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import retrofit2.Response;

import java.io.IOException;
import java.util.List;

@RequiredArgsConstructor
@Slf4j
public class LocalPredictionService implements PredictionService {

	private final PredictionApi predictionApi;

	@Override
	public NamePredictionResult name(String text) throws IOException {
		Response<PredictNameResponse> response = this.predictionApi.name(new PredictNamePayload(text)).execute();

		if(!response.isSuccessful()) {
			log.error("Prediction name API returned error status {}: {}", response.code(), response.message());
			return new NamePredictionResult(List.of(), List.of());
		}

		PredictNameResponse body = response.body();
		List<NamePrediction> names = body.names().stream()
			.map((NamePredictionResponse nameResponse) -> new NamePrediction(
				nameResponse.label(),
				nameResponse.confidence()
			))
			.toList();
		List<PlacePrediction> places = body.places().stream()
			.map((PlacePredictionResponse placeResponse) -> new PlacePrediction(
				placeResponse.label(),
				placeResponse.confidence()
			))
			.toList();

		return new NamePredictionResult(names, places);
	}

	@Override
	public List<CategoryPrediction> category(String nameLabel) throws IOException {
		Response<PredictCategoryResponse> response = this.predictionApi.category(new PredictCategoryPayload(nameLabel))
			.execute();

		if(!response.isSuccessful()) {
			log.error("Prediction category API returned error status {}: {}", response.code(), response.message());
			return List.of();
		}

		return response.body().categories().stream()
			.map((CategoryPredictionResponse categoryResponse) -> new CategoryPrediction(
				categoryResponse.label(),
				categoryResponse.confidence()
			))
			.toList();
	}

}
