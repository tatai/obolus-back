package es.tatai.obolus.back.infrastructure.api;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record TrainCategoryPayload(
	@JsonProperty("data") List<TrainCategorySamplePayload> data
) {
}
