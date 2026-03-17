package es.tatai.obolus.back.infrastructure.api;

import com.fasterxml.jackson.annotation.JsonProperty;

public record TrainNameSamplePayload(
	@JsonProperty("text") String text,
	@JsonProperty("labels") TrainNameLabelsPayload labels
) {
}
