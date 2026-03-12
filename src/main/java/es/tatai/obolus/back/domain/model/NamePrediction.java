package es.tatai.obolus.back.domain.model;

import java.math.BigDecimal;

public record NamePrediction(
	String label,
	BigDecimal confidence
) {
}
