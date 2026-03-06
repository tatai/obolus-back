package es.tatai.accounting.back.domain.model;

public record ProjectFileConfiguration(
	int startRow,
	int dateColumn,
	int textColumn,
	int amountColumn,
	String dateFormat,
	char separator
) {
}
