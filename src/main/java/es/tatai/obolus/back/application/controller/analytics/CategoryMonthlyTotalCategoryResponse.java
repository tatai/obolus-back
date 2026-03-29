package es.tatai.obolus.back.application.controller.analytics;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.UUID;

public record CategoryMonthlyTotalCategoryResponse(
	@JsonProperty("id") UUID id,
	@JsonProperty("name") String name,
	@JsonProperty("group") CategoryMonthlyTotalCategoryGroupResponse group,
	@JsonProperty("expense") boolean expense
) {
}
