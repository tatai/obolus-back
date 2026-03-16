package es.tatai.obolus.back.infrastructure.service;

import es.tatai.obolus.back.domain.service.TabularDataParser;
import es.tatai.obolus.back.domain.service.TabularDataParserFactory;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class LocalTabularDataParserFactory implements TabularDataParserFactory {

	private final TabularDataParser csvTabularDataParser;
	private final TabularDataParser excelTabularDataParser;

	@Override
	public TabularDataParser create(String fileType) {
		return switch (fileType.toUpperCase()) {
			case "CSV"  -> this.csvTabularDataParser;
			case "XLSX" -> this.excelTabularDataParser;
			default -> throw new IllegalArgumentException("Unsupported file type: " + fileType);
		};
	}

}
