package es.tatai.accounting.back.infrastructure.api;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record PredictNameResponse(
	@JsonProperty("names") List<NamePrediction> names,
	@JsonProperty("places") List<PlacePrediction> places
) {
}

