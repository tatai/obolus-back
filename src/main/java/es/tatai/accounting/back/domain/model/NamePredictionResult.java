package es.tatai.accounting.back.domain.model;

import java.util.List;

public record NamePredictionResult(
	List<NamePrediction> names,
	List<PlacePrediction> places
) {
}
