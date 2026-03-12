package es.tatai.obolus.back.domain.model;

import java.math.BigDecimal;

public record CategoryPrediction(
	String label,
	BigDecimal confidence
) {
}
