package es.tatai.accounting.back.infrastructure.api;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record PredictCategoryResponse(
	@JsonProperty("categories") List<CategoryPredictionResponse> categories
) {
}

