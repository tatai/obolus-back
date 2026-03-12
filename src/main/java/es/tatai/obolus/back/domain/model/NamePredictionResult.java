package es.tatai.obolus.back.domain.model;

import java.util.List;

public record NamePredictionResult(
	List<NamePrediction> names,
	List<PlacePrediction> places
) {
}
