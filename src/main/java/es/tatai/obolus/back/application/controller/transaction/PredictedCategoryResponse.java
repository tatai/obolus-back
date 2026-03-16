package es.tatai.obolus.back.application.controller.transaction;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.UUID;

public record PredictedCategoryResponse(
	@JsonProperty("id") UUID id,
	@JsonProperty("confidence") BigDecimal confidence
) {
}
