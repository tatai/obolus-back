package es.tatai.obolus.back.application.controller.transaction;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.UUID;

public record TransactionCategoryResponse(
	@JsonProperty("id") UUID id,
	@JsonProperty("name") String name,
	@JsonProperty("categoryGroup") TransactionCategoryGroupResponse categoryGroup
) {
}
