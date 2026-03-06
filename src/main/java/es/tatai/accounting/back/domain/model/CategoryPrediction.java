package es.tatai.accounting.back.domain.model;

import java.math.BigDecimal;

public record CategoryPrediction(
	String label,
	BigDecimal confidence
) {
}
