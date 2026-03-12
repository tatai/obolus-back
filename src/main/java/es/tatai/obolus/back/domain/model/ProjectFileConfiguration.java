package es.tatai.obolus.back.domain.model;

public record ProjectFileConfiguration(
	int startRow,
	int dateColumn,
	int textColumn,
	int amountColumn,
	String dateFormat,
	char separator
) {
}
