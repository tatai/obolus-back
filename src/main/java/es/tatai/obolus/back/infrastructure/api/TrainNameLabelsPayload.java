package es.tatai.obolus.back.infrastructure.api;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record TrainNameLabelsPayload(
	@JsonProperty("name") String name,
	@JsonProperty("place") String place
) {
}
