package es.tatai.obolus.back.infrastructure.api;

import com.fasterxml.jackson.annotation.JsonProperty;

public record TrainCategorySamplePayload(
	@JsonProperty("name") String name,
	@JsonProperty("label") String label
) {
}
