package es.tatai.obolus.back.domain.model;

import java.math.BigDecimal;

public record PlaceLabelPrediction(
	String label,
	BigDecimal confidence
) {
}
