package es.tatai.obolus.back.application.controller.analytics;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record CategoryMonthlyTotalsResponse(
	@JsonProperty("rows") List<CategoryMonthlyTotalResponse> rows
) {
}
