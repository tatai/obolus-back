package es.tatai.obolus.back.domain.model;

import java.math.BigDecimal;

public record PlacePrediction(
	String label,
	BigDecimal confidence
) {
}
