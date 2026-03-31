package es.tatai.obolus.back.infrastructure.service;

import es.tatai.obolus.back.domain.exception.InvalidTabularDataException;
import es.tatai.obolus.back.domain.model.TabularData;
import es.tatai.obolus.back.domain.model.TabularRow;
import es.tatai.obolus.back.domain.service.TabularDataParser;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CsvTabularDataParser implements TabularDataParser {

	@Override
	public TabularData parse(byte[] content, char separator) throws InvalidTabularDataException {
		TabularData.Builder dataBuilder = new TabularData.Builder();
		CSVFormat format = CSVFormat.DEFAULT.builder()
			.setDelimiter(separator)
			.build();

		int rowIndex = 0;
		try (CSVParser parser = CSVParser.parse(new String(content, StandardCharsets.UTF_8), format)) {
			for (CSVRecord record : parser) {
				List<String> cells = new ArrayList<>();
				record.forEach((String cell) -> cells.add(cell));
				dataBuilder.addRow(new TabularRow(rowIndex++, cells));
			}
		} catch (Exception e) {
			throw new InvalidTabularDataException("Failed to parse CSV content", e);
		}

		return dataBuilder.build();
	}

}
