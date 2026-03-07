package es.tatai.accounting.back.application.controller.transaction;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record PredictedCategoryResponse(
	@JsonProperty("label") String label,
	@JsonProperty("confidence") BigDecimal confidence
) {
}
