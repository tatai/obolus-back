package es.tatai.obolus.back.infrastructure.service;

import es.tatai.obolus.back.domain.exception.InvalidTabularDataException;
import es.tatai.obolus.back.domain.model.TabularData;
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

	@Test
	void given_csv_with_escaped_double_quotes_in_quoted_field_then_unescape_them() throws InvalidTabularDataException {
		String csv = "normal;\"Depósito en \"\"Cuenta Remunerada\"\"\"";
		byte[] content = csv.getBytes(StandardCharsets.UTF_8);

		TabularData result = this.parser.parse(content, ';');

		assertEquals(1, result.rowCount());
		assertEquals("normal", result.rows(0).iterator().next().getCell(0));
		assertEquals("Depósito en \"Cuenta Remunerada\"", result.rows(0).iterator().next().getCell(1));
	}

	@Test
	void given_csv_with_quoted_field_then_strip_surrounding_quotes() throws InvalidTabularDataException {
		String csv = "\"hello\";\"world\"";
		byte[] content = csv.getBytes(StandardCharsets.UTF_8);

		TabularData result = this.parser.parse(content, ';');

		assertEquals(1, result.rowCount());
		assertEquals("hello", result.rows(0).iterator().next().getCell(0));
		assertEquals("world", result.rows(0).iterator().next().getCell(1));
	}

	@Test
	void given_csv_with_separator_inside_quoted_field_then_treat_as_single_cell() throws InvalidTabularDataException {
		String csv = "\"value;with;separators\";plain";
		byte[] content = csv.getBytes(StandardCharsets.UTF_8);

		TabularData result = this.parser.parse(content, ';');

		assertEquals(1, result.rowCount());
		assertEquals(2, result.rows(0).iterator().next().cellCount());
		assertEquals("value;with;separators", result.rows(0).iterator().next().getCell(0));
		assertEquals("plain", result.rows(0).iterator().next().getCell(1));
	}

	@Test
	void given_csv_with_empty_quoted_field_then_return_empty_string() throws InvalidTabularDataException {
		String csv = "first;\"\";third";
		byte[] content = csv.getBytes(StandardCharsets.UTF_8);

		TabularData result = this.parser.parse(content, ';');

		assertEquals(1, result.rowCount());
		assertEquals("first", result.rows(0).iterator().next().getCell(0));
		assertEquals("", result.rows(0).iterator().next().getCell(1));
		assertEquals("third", result.rows(0).iterator().next().getCell(2));
	}

	@Test
	void given_csv_with_mixed_quoted_and_unquoted_fields_then_parse_all_correctly() throws InvalidTabularDataException {
		String csv = "id;description;amount\n3;\"Transfer to \"\"Savings Account\"\"\";150\n9;plain deposit;275\n14;\"Final \"\"entry\"\"\";80";
		byte[] content = csv.getBytes(StandardCharsets.UTF_8);

		TabularData result = this.parser.parse(content, ';');

		assertEquals(4, result.rowCount());
		assertEquals("id", result.rows(0).iterator().next().getCell(0));
		assertEquals("description", result.rows(0).iterator().next().getCell(1));
		assertEquals("amount", result.rows(0).iterator().next().getCell(2));
		assertEquals("3", result.rows(1).iterator().next().getCell(0));
		assertEquals("Transfer to \"Savings Account\"", result.rows(1).iterator().next().getCell(1));
		assertEquals("150", result.rows(1).iterator().next().getCell(2));
		assertEquals("9", result.rows(2).iterator().next().getCell(0));
		assertEquals("plain deposit", result.rows(2).iterator().next().getCell(1));
		assertEquals("275", result.rows(2).iterator().next().getCell(2));
		assertEquals("14", result.rows(3).iterator().next().getCell(0));
		assertEquals("Final \"entry\"", result.rows(3).iterator().next().getCell(1));
		assertEquals("80", result.rows(3).iterator().next().getCell(2));
	}

}
