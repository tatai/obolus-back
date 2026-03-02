package es.tatai.accounting.back.domain.model;

public record CsvMappingConfiguration(
	int startRow,
	int dateColumn,
	String dateFormat,
	int textColumn,
	int amountColumn,
	char separator
) {

	public static CsvMappingConfiguration defaultConfiguration() {
		return new CsvMappingConfiguration(1, 0, "yyyy-MM-dd", 2, 4, ';');
	}

}



