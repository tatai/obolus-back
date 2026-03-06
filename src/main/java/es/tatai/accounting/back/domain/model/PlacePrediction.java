package es.tatai.accounting.back.domain.model;

import java.math.BigDecimal;

public record PlacePrediction(
	String label,
	BigDecimal confidence
) {
}
