package es.tatai.obolus.back.domain.model;

import java.util.Optional;

public record UpdateProductFileConfigurationInput(
	int startRow,
	int dateColumn,
	int textColumn,
	int amountColumn,
	String separator,
	Optional<Integer> feeColumn
) {
}
