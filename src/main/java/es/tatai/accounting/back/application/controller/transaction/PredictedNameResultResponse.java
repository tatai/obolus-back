package es.tatai.accounting.back.application.controller.transaction;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record PredictedNameResultResponse(
	@JsonProperty("names") List<PredictedNameResponse> names,
	@JsonProperty("places") List<PredictedPlaceResponse> places
) {
}
