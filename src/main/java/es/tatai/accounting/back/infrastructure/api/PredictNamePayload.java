package es.tatai.accounting.back.infrastructure.api;

import com.fasterxml.jackson.annotation.JsonProperty;

public record PredictNamePayload(
	@JsonProperty("text") String text
) {
}

