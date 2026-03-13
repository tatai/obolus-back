package es.tatai.obolus.back.application.controller.transaction;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record TransactionListResponse(
	@JsonProperty("transactions") List<TransactionResponse> transactions,
	@JsonProperty("page") int page,
	@JsonProperty("totalPages") int totalPages,
	@JsonProperty("totalItems") long totalItems
) {
}

