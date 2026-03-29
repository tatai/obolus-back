package es.tatai.obolus.back.application.controller.analytics;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.UUID;

public record CategoryMonthlyTotalCategoryGroupResponse(
	@JsonProperty("id") UUID id,
	@JsonProperty("name") String name
) {
}
