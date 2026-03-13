package es.tatai.obolus.back.domain.model;

import java.util.List;

public record NameLabelPredictionResult(
	List<NameLabelPrediction> names,
	List<PlaceLabelPrediction> places
) {
}
