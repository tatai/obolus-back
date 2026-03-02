package es.tatai.accounting.back.infrastructure.service;

import es.tatai.accounting.back.domain.exception.InvalidCsvException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CsvTabularDataParserTest {

	@InjectMocks
	private CsvTabularDataParser parser;

	@Test
	void given_csv_content_then_parse_into_array() throws InvalidCsvException {
		String csv = "header1;header2;header3\nvalue1;value2;value3";
		byte[] content = csv.getBytes(StandardCharsets.UTF_8);

		List<String[]> result = this.parser.parse(content, ';');

		assertEquals(2, result.size());
		assertArrayEquals(new String[]{"header1", "header2", "header3"}, result.get(0));
		assertArrayEquals(new String[]{"value1", "value2", "value3"}, result.get(1));
	}

	@Test
	void given_csv_content_with_comma_separator_then_parse_correctly() throws InvalidCsvException {
		String csv = "header1,header2,header3\nvalue1,value2,value3";
		byte[] content = csv.getBytes(StandardCharsets.UTF_8);

		List<String[]> result = this.parser.parse(content, ',');

		assertEquals(2, result.size());
		assertArrayEquals(new String[]{"header1", "header2", "header3"}, result.get(0));
		assertArrayEquals(new String[]{"value1", "value2", "value3"}, result.get(1));
	}

	@Test
	void given_empty_content_then_return_empty_list() throws InvalidCsvException {
		byte[] content = "".getBytes(StandardCharsets.UTF_8);

		List<String[]> result = this.parser.parse(content, ';');

		assertEquals(0, result.size());
	}

	@Test
	void given_single_line_then_return_single_row() throws InvalidCsvException {
		String csv = "value1;value2;value3";
		byte[] content = csv.getBytes(StandardCharsets.UTF_8);

		List<String[]> result = this.parser.parse(content, ';');

		assertEquals(1, result.size());
		assertArrayEquals(new String[]{"value1", "value2", "value3"}, result.get(0));
	}

	@Test
	void given_multiple_lines_then_return_all_rows() throws InvalidCsvException {
		String csv = "row1col1;row1col2\nrow2col1;row2col2\nrow3col1;row3col2";
		byte[] content = csv.getBytes(StandardCharsets.UTF_8);

		List<String[]> result = this.parser.parse(content, ';');

		assertEquals(3, result.size());
		assertArrayEquals(new String[]{"row1col1", "row1col2"}, result.get(0));
		assertArrayEquals(new String[]{"row2col1", "row2col2"}, result.get(1));
		assertArrayEquals(new String[]{"row3col1", "row3col2"}, result.get(2));
	}

}

