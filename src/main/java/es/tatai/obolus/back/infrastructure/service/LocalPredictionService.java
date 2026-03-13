package es.tatai.obolus.back.infrastructure.service;

import es.tatai.obolus.back.domain.model.CategoryLabelPrediction;
import es.tatai.obolus.back.domain.model.NameLabelPrediction;
import es.tatai.obolus.back.domain.model.NameLabelPredictionResult;
import es.tatai.obolus.back.domain.model.PlaceLabelPrediction;
import es.tatai.obolus.back.domain.service.PredictionService;
import es.tatai.obolus.back.infrastructure.api.CategoryPredictionResponse;
import es.tatai.obolus.back.infrastructure.api.NamePredictionResponse;
import es.tatai.obolus.back.infrastructure.api.PlacePredictionResponse;
import es.tatai.obolus.back.infrastructure.api.PredictCategoryPayload;
import es.tatai.obolus.back.infrastructure.api.PredictCategoryResponse;
import es.tatai.obolus.back.infrastructure.api.PredictNamePayload;
import es.tatai.obolus.back.infrastructure.api.PredictNameResponse;
import es.tatai.obolus.back.infrastructure.api.PredictionApi;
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
	public NameLabelPredictionResult name(String text) throws IOException {
		Response<PredictNameResponse> response = this.predictionApi.name(new PredictNamePayload(text)).execute();

		if(!response.isSuccessful()) {
			log.error("Prediction name API returned error status {}: {}", response.code(), response.message());
			return new NameLabelPredictionResult(List.of(), List.of());
		}

		PredictNameResponse body = response.body();
		List<NameLabelPrediction> names = body.names().stream()
			.map((NamePredictionResponse nameResponse) -> new NameLabelPrediction(
				nameResponse.label(),
				nameResponse.confidence()
			))
			.toList();
		List<PlaceLabelPrediction> places = body.places().stream()
			.map((PlacePredictionResponse placeResponse) -> new PlaceLabelPrediction(
				placeResponse.label(),
				placeResponse.confidence()
			))
			.toList();

		return new NameLabelPredictionResult(names, places);
	}

	@Override
	public List<CategoryLabelPrediction> category(String nameLabel) throws IOException {
		Response<PredictCategoryResponse> response = this.predictionApi.category(new PredictCategoryPayload(nameLabel))
			.execute();

		if(!response.isSuccessful()) {
			log.error("Prediction category API returned error status {}: {}", response.code(), response.message());
			return List.of();
		}

		return response.body().categories().stream()
			.map((CategoryPredictionResponse categoryResponse) -> new CategoryLabelPrediction(
				categoryResponse.label(),
				categoryResponse.confidence()
			))
			.toList();
	}

}
