package es.tatai.obolus.back.domain.model;

import java.math.BigDecimal;
import java.util.UUID;

public record CategoryPrediction(
	UUID id,
	String label,
	BigDecimal confidence
) {
}
