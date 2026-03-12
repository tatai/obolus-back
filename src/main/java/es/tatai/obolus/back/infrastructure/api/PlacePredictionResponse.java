package es.tatai.obolus.back.infrastructure.api;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public record PlacePredictionResponse(
	@JsonProperty("label") String label,
	@JsonProperty("confidence") BigDecimal confidence
) {
}


