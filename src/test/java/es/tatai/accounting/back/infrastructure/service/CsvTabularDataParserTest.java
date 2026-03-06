package es.tatai.accounting.back.infrastructure.service;

import es.tatai.accounting.back.domain.exception.InvalidTabularDataException;
import es.tatai.accounting.back.domain.model.TabularData;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CsvTabularDataParserTest {

	@InjectMocks
	private CsvTabularDataParser parser;

	@Test
	void given_csv_content_then_parse_into_array() throws InvalidTabularDataException {
		String csv = "header1;header2;header3\nvalue1;value2;value3";
		byte[] content = csv.getBytes(StandardCharsets.UTF_8);

		TabularData result = this.parser.parse(content, ';');

		assertEquals(2, result.rowCount());
		assertEquals("header1", result.rows(0).iterator().next().getCell(0));
		assertEquals("header2", result.rows(0).iterator().next().getCell(1));
		assertEquals("header3", result.rows(0).iterator().next().getCell(2));
		assertEquals("value1", result.rows(1).iterator().next().getCell(0));
		assertEquals("value2", result.rows(1).iterator().next().getCell(1));
		assertEquals("value3", result.rows(1).iterator().next().getCell(2));
	}

	@Test
	void given_csv_content_with_comma_separator_then_parse_correctly() throws InvalidTabularDataException {
		String csv = "header1,header2,header3\nvalue1,value2,value3";
		byte[] content = csv.getBytes(StandardCharsets.UTF_8);

		TabularData result = this.parser.parse(content, ',');

		assertEquals(2, result.rowCount());
		assertEquals("header1", result.rows(0).iterator().next().getCell(0));
		assertEquals("value1", result.rows(1).iterator().next().getCell(0));
	}

	@Test
	void given_empty_content_then_return_empty_list() throws InvalidTabularDataException {
		byte[] content = "".getBytes(StandardCharsets.UTF_8);

		TabularData result = this.parser.parse(content, ';');

		assertEquals(0, result.rowCount());
	}

	@Test
	void given_single_line_then_return_single_row() throws InvalidTabularDataException {
		String csv = "value1;value2;value3";
		byte[] content = csv.getBytes(StandardCharsets.UTF_8);

		TabularData result = this.parser.parse(content, ';');

		assertEquals(1, result.rowCount());
		assertEquals("value1", result.rows(0).iterator().next().getCell(0));
		assertEquals("value2", result.rows(0).iterator().next().getCell(1));
		assertEquals("value3", result.rows(0).iterator().next().getCell(2));
	}

	@Test
	void given_multiple_lines_then_return_all_rows() throws InvalidTabularDataException {
		String csv = "row1col1;row1col2\nrow2col1;row2col2\nrow3col1;row3col2";
		byte[] content = csv.getBytes(StandardCharsets.UTF_8);

		TabularData result = this.parser.parse(content, ';');

		assertEquals(3, result.rowCount());
		assertEquals("row1col1", result.rows(0).iterator().next().getCell(0));
		assertEquals("row1col2", result.rows(0).iterator().next().getCell(1));
		assertEquals("row2col1", result.rows(1).iterator().next().getCell(0));
		assertEquals("row2col2", result.rows(1).iterator().next().getCell(1));
		assertEquals("row3col1", result.rows(2).iterator().next().getCell(0));
		assertEquals("row3col2", result.rows(2).iterator().next().getCell(1));
	}

}
