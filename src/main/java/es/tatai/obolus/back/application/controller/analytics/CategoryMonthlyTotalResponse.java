package es.tatai.obolus.back.application.controller.analytics;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public record CategoryMonthlyTotalResponse(
	@JsonProperty("category") CategoryMonthlyTotalCategoryResponse category,
	@JsonProperty("year") int year,
	@JsonProperty("month") int month,
	@JsonProperty("total") BigDecimal total
) {
}
