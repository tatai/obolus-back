package es.tatai.obolus.back.domain.model;

public record UpdateProductFileConfigurationInput(
	int startRow,
	int dateColumn,
	int textColumn,
	int amountColumn,
	String dateFormat,
	String separator
) {
}
