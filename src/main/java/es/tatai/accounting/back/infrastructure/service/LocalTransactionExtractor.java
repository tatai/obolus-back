package es.tatai.accounting.back.infrastructure.service;

import es.tatai.accounting.back.domain.exception.InvalidCsvException;
import es.tatai.accounting.back.domain.model.CsvMappingConfiguration;
import es.tatai.accounting.back.domain.model.Transaction;
import es.tatai.accounting.back.domain.service.TransactionExtractor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class LocalTransactionExtractor implements TransactionExtractor {

	@Override
	public List<Transaction> extract(List<String[]> data, CsvMappingConfiguration configuration) throws InvalidCsvException {
		List<Transaction> transactions = new ArrayList<>();
		DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern(configuration.dateFormat());

		for (int i = configuration.startRow(); i < data.size(); i++) {
			String[] row = data.get(i);

			try {
				LocalDate date = extractDate(row, configuration.dateColumn(), dateFormatter);
				String text = extractText(row, configuration.textColumn());
				BigDecimal amount = extractAmount(row, configuration.amountColumn());

				transactions.add(new Transaction(date, text, amount));
			} catch (Exception e) {
				throw new InvalidCsvException("Failed to extract transaction at row " + i, e);
			}
		}

		return transactions;
	}

	private LocalDate extractDate(String[] row, int column, DateTimeFormatter formatter) throws InvalidCsvException {
		if (column >= row.length) {
			throw new InvalidCsvException("Date column " + column + " is out of bounds");
		}

		String value = row[column].trim();
		try {
			return LocalDate.parse(value, formatter);
		} catch (DateTimeParseException e) {
			throw new InvalidCsvException("Invalid date format: " + value, e);
		}
	}

	private String extractText(String[] row, int column) throws InvalidCsvException {
		if (column >= row.length) {
			throw new InvalidCsvException("Text column " + column + " is out of bounds");
		}

		return row[column].trim();
	}

	private BigDecimal extractAmount(String[] row, int column) throws InvalidCsvException {
		if (column >= row.length) {
			throw new InvalidCsvException("Amount column " + column + " is out of bounds");
		}

		String value = row[column].trim().replace(",", ".");
		try {
			return new BigDecimal(value);
		} catch (NumberFormatException e) {
			throw new InvalidCsvException("Invalid amount format: " + value, e);
		}
	}

}



