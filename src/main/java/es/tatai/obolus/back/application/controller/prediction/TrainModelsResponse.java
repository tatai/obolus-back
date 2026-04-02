package es.tatai.obolus.back.application.controller.prediction;

import com.fasterxml.jackson.annotation.JsonProperty;

public record TrainModelsResponse(
	@JsonProperty("nameSamplesCount") int nameSamplesCount,
	@JsonProperty("categorySamplesCount") int categorySamplesCount
) {
}
