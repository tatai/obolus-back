package es.tatai.obolus.back.infrastructure.api;

import com.fasterxml.jackson.annotation.JsonProperty;

public record TrainNameResponse(
	@JsonProperty("samplesCount") int samplesCount
) {
}
