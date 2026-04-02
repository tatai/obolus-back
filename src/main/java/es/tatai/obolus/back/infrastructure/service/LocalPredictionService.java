package es.tatai.obolus.back.infrastructure.service;

import es.tatai.obolus.back.domain.model.CategoryLabelPrediction;
import es.tatai.obolus.back.domain.model.CategoryTrainingSample;
import es.tatai.obolus.back.domain.model.NameLabelPrediction;
import es.tatai.obolus.back.domain.model.NameLabelPredictionResult;
import es.tatai.obolus.back.domain.model.NameTrainingSample;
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
import es.tatai.obolus.back.infrastructure.api.TrainCategoryPayload;
import es.tatai.obolus.back.infrastructure.api.TrainCategoryResponse;
import es.tatai.obolus.back.infrastructure.api.TrainCategorySamplePayload;
import es.tatai.obolus.back.infrastructure.api.TrainNameLabelsPayload;
import es.tatai.obolus.back.infrastructure.api.TrainNamePayload;
import es.tatai.obolus.back.infrastructure.api.TrainNameResponse;
import es.tatai.obolus.back.infrastructure.api.TrainNameSamplePayload;
import es.tatai.obolus.back.infrastructure.exception.ApiRequestException;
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
	public NameLabelPredictionResult name(String text) {
		Response<PredictNameResponse> response;
		try {
			response = this.predictionApi.name(new PredictNamePayload(text)).execute();
		} catch(IOException e) {
			throw new ApiRequestException("Failed to call prediction name API", e);
		}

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
	public List<CategoryLabelPrediction> category(String nameLabel) {
		Response<PredictCategoryResponse> response;
		try {
			response = this.predictionApi.category(new PredictCategoryPayload(nameLabel)).execute();
		} catch(IOException e) {
			throw new ApiRequestException("Failed to call prediction category API", e);
		}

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

	@Override
	public int trainName(List<NameTrainingSample> samples) {
		List<TrainNameSamplePayload> samplePayloads = samples.stream()
			.map((NameTrainingSample sample) -> new TrainNameSamplePayload(
				sample.text(),
				new TrainNameLabelsPayload(sample.name(), sample.place().orElse(null))
			))
			.toList();

		Response<TrainNameResponse> response;
		try {
			response = this.predictionApi.trainName(new TrainNamePayload(samplePayloads)).execute();
		} catch(IOException e) {
			throw new ApiRequestException("Failed to call prediction train name API", e);
		}

		if(!response.isSuccessful()) {
			log.error("Prediction train name API returned error status {}: {}", response.code(), response.message());
			return 0;
		}

		return response.body().samplesCount();
	}

	@Override
	public int trainCategory(List<CategoryTrainingSample> samples) {
		List<TrainCategorySamplePayload> samplePayloads = samples.stream()
			.map((CategoryTrainingSample sample) -> new TrainCategorySamplePayload(sample.name(), sample.label()))
			.toList();

		Response<TrainCategoryResponse> response;
		try {
			response = this.predictionApi.trainCategory(new TrainCategoryPayload(samplePayloads)).execute();
		} catch(IOException e) {
			throw new ApiRequestException("Failed to call prediction train category API", e);
		}

		if(!response.isSuccessful()) {
			log.error(
				"Prediction train category API returned error status {}: {}",
				response.code(),
				response.message()
			);
			return 0;
		}

		return response.body().samplesCount();
	}

}
