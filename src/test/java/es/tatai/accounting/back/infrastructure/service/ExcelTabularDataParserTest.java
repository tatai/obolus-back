package es.tatai.accounting.back.infrastructure.service;

import es.tatai.accounting.back.domain.exception.InvalidTabularDataException;
import es.tatai.accounting.back.domain.model.TabularData;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Calendar;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
class ExcelTabularDataParserTest {

	@InjectMocks
	private ExcelTabularDataParser parser;

	@Test
	void given_excel_content_then_parse_into_array() throws InvalidTabularDataException, IOException {
		byte[] content = createExcelFile(new String[][]{
			{"header1", "header2", "header3"},
			{"value1", "value2", "value3"}
		});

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
	void given_excel_with_numeric_values_then_parse_correctly() throws InvalidTabularDataException, IOException {
		byte[] content = createExcelFileWithNumericValues();

		TabularData result = this.parser.parse(content, ';');

		assertEquals(2, result.rowCount());
		assertEquals("123", result.rows(1).iterator().next().getCell(0));
		assertEquals("45.67", result.rows(1).iterator().next().getCell(1));
	}

	@Test
	void given_excel_with_date_values_then_parse_correctly() throws InvalidTabularDataException, IOException {
		byte[] content = createExcelFileWithDateValue();

		TabularData result = this.parser.parse(content, ';');

		assertEquals(2, result.rowCount());
		assertEquals("2026-02-15", result.rows(1).iterator().next().getCell(0));
	}

	@Test
	void given_excel_with_empty_cells_then_parse_as_empty_string() throws InvalidTabularDataException, IOException {
		byte[] content = createExcelFileWithEmptyCells();

		TabularData result = this.parser.parse(content, ';');

		assertEquals(2, result.rowCount());
		assertEquals("", result.rows(1).iterator().next().getCell(1));
	}

	@Test
	void given_excel_with_boolean_values_then_parse_correctly() throws InvalidTabularDataException, IOException {
		byte[] content = createExcelFileWithBooleanValue();

		TabularData result = this.parser.parse(content, ';');

		assertEquals(2, result.rowCount());
		assertEquals("true", result.rows(1).iterator().next().getCell(0));
	}

	@Test
	void given_invalid_content_then_throw_exception() {
		byte[] content = "not an excel file".getBytes();

		assertThrows(InvalidTabularDataException.class, () -> this.parser.parse(content, ';'));
	}

	@Test
	void given_empty_excel_then_return_empty_list() throws InvalidTabularDataException, IOException {
		byte[] content = createEmptyExcelFile();

		TabularData result = this.parser.parse(content, ';');

		assertEquals(0, result.rowCount());
	}

	private byte[] createExcelFile(String[][] data) throws IOException {
		try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
			Sheet sheet = workbook.createSheet();
			for (int i = 0; i < data.length; i++) {
				Row row = sheet.createRow(i);
				for (int j = 0; j < data[i].length; j++) {
					row.createCell(j).setCellValue(data[i][j]);
				}
			}
			workbook.write(out);
			return out.toByteArray();
		}
	}

	private byte[] createExcelFileWithNumericValues() throws IOException {
		try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
			Sheet sheet = workbook.createSheet();
			Row headerRow = sheet.createRow(0);
			headerRow.createCell(0).setCellValue("Integer");
			headerRow.createCell(1).setCellValue("Decimal");

			Row dataRow = sheet.createRow(1);
			dataRow.createCell(0).setCellValue(123);
			dataRow.createCell(1).setCellValue(45.67);

			workbook.write(out);
			return out.toByteArray();
		}
	}

	private byte[] createExcelFileWithDateValue() throws IOException {
		try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
			Sheet sheet = workbook.createSheet();
			Row headerRow = sheet.createRow(0);
			headerRow.createCell(0).setCellValue("Date");

			Row dataRow = sheet.createRow(1);
			Cell dateCell = dataRow.createCell(0);
			Calendar calendar = Calendar.getInstance();
			calendar.set(2026, Calendar.FEBRUARY, 15, 0, 0, 0);
			dateCell.setCellValue(calendar.getTime());

			org.apache.poi.ss.usermodel.CellStyle dateStyle = workbook.createCellStyle();
			dateStyle.setDataFormat(workbook.createDataFormat().getFormat("yyyy-MM-dd"));
			dateCell.setCellStyle(dateStyle);

			workbook.write(out);
			return out.toByteArray();
		}
	}

	private byte[] createExcelFileWithEmptyCells() throws IOException {
		try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
			Sheet sheet = workbook.createSheet();
			Row headerRow = sheet.createRow(0);
			headerRow.createCell(0).setCellValue("Col1");
			headerRow.createCell(1).setCellValue("Col2");
			headerRow.createCell(2).setCellValue("Col3");

			Row dataRow = sheet.createRow(1);
			dataRow.createCell(0).setCellValue("value1");
			dataRow.createCell(2).setCellValue("value3");

			workbook.write(out);
			return out.toByteArray();
		}
	}

	private byte[] createExcelFileWithBooleanValue() throws IOException {
		try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
			Sheet sheet = workbook.createSheet();
			Row headerRow = sheet.createRow(0);
			headerRow.createCell(0).setCellValue("Boolean");

			Row dataRow = sheet.createRow(1);
			dataRow.createCell(0).setCellValue(true);

			workbook.write(out);
			return out.toByteArray();
		}
	}

	private byte[] createEmptyExcelFile() throws IOException {
		try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
			workbook.createSheet();
			workbook.write(out);
			return out.toByteArray();
		}
	}

}
