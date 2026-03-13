package es.tatai.obolus.back.domain.model;

import java.math.BigDecimal;

public record CategoryLabelPrediction(
	String label,
	BigDecimal confidence
) {
}
