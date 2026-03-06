package es.tatai.accounting.back.infrastructure.api;

import com.fasterxml.jackson.annotation.JsonProperty;

public record PredictCategoryPayload(
	@JsonProperty("name_label") String nameLabel
) {
}

