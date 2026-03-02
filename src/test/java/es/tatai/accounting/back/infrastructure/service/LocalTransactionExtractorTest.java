package es.tatai.accounting.back.infrastructure.service;

import es.tatai.accounting.back.domain.exception.InvalidCsvException;
import es.tatai.accounting.back.domain.model.CsvMappingConfiguration;
import es.tatai.accounting.back.domain.model.Transaction;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
class LocalTransactionExtractorTest {

	@InjectMocks
	private LocalTransactionExtractor extractor;

	@Test
	void given_valid_data_then_extract_transactions() throws InvalidCsvException {
		List<String[]> data = Arrays.asList(
			new String[]{"Date", "Col1", "Text", "Col3", "Amount"},
			new String[]{"2026-02-01", "skip", "Payment 1", "skip", "123.45"},
			new String[]{"2026-02-02", "skip", "Payment 2", "skip", "67.89"}
		);
		CsvMappingConfiguration configuration = CsvMappingConfiguration.defaultConfiguration();

		List<Transaction> transactions = this.extractor.extract(data, configuration);

		assertEquals(2, transactions.size());
		assertEquals(LocalDate.of(2026, 2, 1), transactions.get(0).date());
		assertEquals("Payment 1", transactions.get(0).text());
		assertEquals(new BigDecimal("123.45"), transactions.get(0).amount());
		assertEquals(LocalDate.of(2026, 2, 2), transactions.get(1).date());
		assertEquals("Payment 2", transactions.get(1).text());
		assertEquals(new BigDecimal("67.89"), transactions.get(1).amount());
	}

	@Test
	void given_amount_with_comma_then_parse_correctly() throws InvalidCsvException {
		List<String[]> data = Arrays.asList(
			new String[]{"Date", "Col1", "Text", "Col3", "Amount"},
			new String[]{"2026-02-01", "skip", "Payment", "skip", "123,45"}
		);
		CsvMappingConfiguration configuration = CsvMappingConfiguration.defaultConfiguration();

		List<Transaction> transactions = this.extractor.extract(data, configuration);

		assertEquals(1, transactions.size());
		assertEquals(new BigDecimal("123.45"), transactions.get(0).amount());
	}

	@Test
	void given_data_with_whitespace_then_trim_values() throws InvalidCsvException {
		List<String[]> data = Arrays.asList(
			new String[]{"Date", "Col1", "Text", "Col3", "Amount"},
			new String[]{"  2026-02-01  ", "skip", "  Payment  ", "skip", "  123.45  "}
		);
		CsvMappingConfiguration configuration = CsvMappingConfiguration.defaultConfiguration();

		List<Transaction> transactions = this.extractor.extract(data, configuration);

		assertEquals(1, transactions.size());
		assertEquals(LocalDate.of(2026, 2, 1), transactions.get(0).date());
		assertEquals("Payment", transactions.get(0).text());
		assertEquals(new BigDecimal("123.45"), transactions.get(0).amount());
	}

	@Test
	void given_invalid_date_format_then_throw_exception() {
		List<String[]> data = Arrays.asList(
			new String[]{"Date", "Col1", "Text", "Col3", "Amount"},
			new String[]{"01/02/2026", "skip", "Payment", "skip", "123.45"}
		);
		CsvMappingConfiguration configuration = CsvMappingConfiguration.defaultConfiguration();

		assertThrows(InvalidCsvException.class, () -> this.extractor.extract(data, configuration));
	}

	@Test
	void given_invalid_amount_format_then_throw_exception() {
		List<String[]> data = Arrays.asList(
			new String[]{"Date", "Col1", "Text", "Col3", "Amount"},
			new String[]{"2026-02-01", "skip", "Payment", "skip", "invalid"}
		);
		CsvMappingConfiguration configuration = CsvMappingConfiguration.defaultConfiguration();

		assertThrows(InvalidCsvException.class, () -> this.extractor.extract(data, configuration));
	}

	@Test
	void given_date_column_out_of_bounds_then_throw_exception() {
		List<String[]> data = Arrays.asList(
			new String[]{"Date"},
			new String[]{"2026-02-01"}
		);
		CsvMappingConfiguration configuration = new CsvMappingConfiguration(1, 10, "yyyy-MM-dd", 2, 4, ';');

		assertThrows(InvalidCsvException.class, () -> this.extractor.extract(data, configuration));
	}

	@Test
	void given_text_column_out_of_bounds_then_throw_exception() {
		List<String[]> data = Arrays.asList(
			new String[]{"Date", "Col1"},
			new String[]{"2026-02-01", "skip"}
		);
		CsvMappingConfiguration configuration = new CsvMappingConfiguration(1, 0, "yyyy-MM-dd", 10, 4, ';');

		assertThrows(InvalidCsvException.class, () -> this.extractor.extract(data, configuration));
	}

	@Test
	void given_amount_column_out_of_bounds_then_throw_exception() {
		List<String[]> data = Arrays.asList(
			new String[]{"Date", "Col1", "Text"},
			new String[]{"2026-02-01", "skip", "Payment"}
		);
		CsvMappingConfiguration configuration = new CsvMappingConfiguration(1, 0, "yyyy-MM-dd", 2, 10, ';');

		assertThrows(InvalidCsvException.class, () -> this.extractor.extract(data, configuration));
	}

	@Test
	void given_custom_date_format_then_parse_correctly() throws InvalidCsvException {
		List<String[]> data = Arrays.asList(
			new String[]{"Date", "Col1", "Text", "Col3", "Amount"},
			new String[]{"01/02/2026", "skip", "Payment", "skip", "123.45"}
		);
		CsvMappingConfiguration configuration = new CsvMappingConfiguration(1, 0, "dd/MM/yyyy", 2, 4, ';');

		List<Transaction> transactions = this.extractor.extract(data, configuration);

		assertEquals(1, transactions.size());
		assertEquals(LocalDate.of(2026, 2, 1), transactions.get(0).date());
	}

	@Test
	void given_only_header_row_then_return_empty_list() throws InvalidCsvException {
		List<String[]> data = Collections.singletonList(
			new String[]{"Date", "Col1", "Text", "Col3", "Amount"}
		);
		CsvMappingConfiguration configuration = CsvMappingConfiguration.defaultConfiguration();

		List<Transaction> transactions = this.extractor.extract(data, configuration);

		assertEquals(0, transactions.size());
	}

	@Test
	void given_negative_amount_then_parse_correctly() throws InvalidCsvException {
		List<String[]> data = Arrays.asList(
			new String[]{"Date", "Col1", "Text", "Col3", "Amount"},
			new String[]{"2026-02-01", "skip", "Refund", "skip", "-50.00"}
		);
		CsvMappingConfiguration configuration = CsvMappingConfiguration.defaultConfiguration();

		List<Transaction> transactions = this.extractor.extract(data, configuration);

		assertEquals(1, transactions.size());
		assertEquals(new BigDecimal("-50.00"), transactions.get(0).amount());
	}

}





