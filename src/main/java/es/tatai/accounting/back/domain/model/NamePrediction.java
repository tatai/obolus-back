package es.tatai.accounting.back.domain.model;

import java.math.BigDecimal;

public record NamePrediction(
	String label,
	BigDecimal confidence
) {
}
