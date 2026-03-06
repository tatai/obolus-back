package es.tatai.accounting.back.infrastructure.api;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public record CategoryPredictionResponse(
	@JsonProperty("label") String label,
	@JsonProperty("confidence") BigDecimal confidence
) {
}


