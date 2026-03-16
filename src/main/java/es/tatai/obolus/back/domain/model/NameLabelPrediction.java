package es.tatai.obolus.back.domain.model;

import java.math.BigDecimal;

public record NameLabelPrediction(
	String label,
	BigDecimal confidence
) {
}
