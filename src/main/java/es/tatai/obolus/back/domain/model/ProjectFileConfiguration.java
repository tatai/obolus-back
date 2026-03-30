package es.tatai.obolus.back.domain.model;

import java.util.Optional;

public record ProjectFileConfiguration(
	int startRow,
	int dateColumn,
	int textColumn,
	int amountColumn,
	char separator,
	Optional<Integer> feeColumn
) {
}
