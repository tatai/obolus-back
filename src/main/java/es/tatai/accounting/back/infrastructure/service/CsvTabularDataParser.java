package es.tatai.accounting.back.infrastructure.service;

import es.tatai.accounting.back.domain.exception.InvalidCsvException;
import es.tatai.accounting.back.domain.service.TabularDataParser;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CsvTabularDataParser implements TabularDataParser {

	@Override
	public List<String[]> parse(byte[] content, char separator) throws InvalidCsvException {
		List<String[]> result = new ArrayList<>();

		try (BufferedReader reader = new BufferedReader(
			new InputStreamReader(new ByteArrayInputStream(content), StandardCharsets.UTF_8)
		)) {
			String line;
			while ((line = reader.readLine()) != null) {
				result.add(line.split(String.valueOf(separator)));
			}
		} catch (Exception e) {
			throw new InvalidCsvException("Failed to parse CSV content", e);
		}

		return result;
	}

}

