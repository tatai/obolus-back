package es.tatai.accounting.back.infrastructure.service;

import es.tatai.accounting.back.domain.exception.InvalidTabularDataException;
import es.tatai.accounting.back.domain.model.TabularData;
import es.tatai.accounting.back.domain.model.TabularRow;
import es.tatai.accounting.back.domain.service.TabularDataParser;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class CsvTabularDataParser implements TabularDataParser {

	@Override
	public TabularData parse(byte[] content, char separator) throws InvalidTabularDataException {
		TabularData.Builder dataBuilder = new TabularData.Builder();

		int rowIndex = 0;
		try(BufferedReader reader = new BufferedReader(
			new InputStreamReader(new ByteArrayInputStream(content), StandardCharsets.UTF_8)
		)) {
			String line;
			while ((line = reader.readLine()) != null) {
				dataBuilder.addRow(new TabularRow(rowIndex++, Arrays.asList(line.split(String.valueOf(separator)))));
			}
		} catch(Exception e) {
			throw new InvalidTabularDataException("Failed to parse CSV content", e);
		}

		return dataBuilder.build();
	}

}

