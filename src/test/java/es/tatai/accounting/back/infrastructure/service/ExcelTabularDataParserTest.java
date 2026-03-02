package es.tatai.accounting.back.infrastructure.service;

import es.tatai.accounting.back.domain.exception.InvalidCsvException;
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
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ExcelTabularDataParserTest {

	@InjectMocks
	private ExcelTabularDataParser parser;

	@Test
	void given_excel_content_then_parse_into_array() throws InvalidCsvException, IOException {
		byte[] content = createExcelFile(new String[][]{
			{"header1", "header2", "header3"},
			{"value1", "value2", "value3"}
		});

		List<String[]> result = this.parser.parse(content, ';');

		assertEquals(2, result.size());
		assertArrayEquals(new String[]{"header1", "header2", "header3"}, result.get(0));
		assertArrayEquals(new String[]{"value1", "value2", "value3"}, result.get(1));
	}

	@Test
	void given_excel_with_numeric_values_then_parse_correctly() throws InvalidCsvException, IOException {
		byte[] content = createExcelFileWithNumericValues();

		List<String[]> result = this.parser.parse(content, ';');

		assertEquals(2, result.size());
		assertEquals("123", result.get(1)[0]);
		assertEquals("45.67", result.get(1)[1]);
	}

	@Test
	void given_excel_with_date_values_then_parse_correctly() throws InvalidCsvException, IOException {
		byte[] content = createExcelFileWithDateValue();

		List<String[]> result = this.parser.parse(content, ';');

		assertEquals(2, result.size());
		assertEquals("2026-02-15", result.get(1)[0]);
	}

	@Test
	void given_excel_with_empty_cells_then_parse_as_empty_string() throws InvalidCsvException, IOException {
		byte[] content = createExcelFileWithEmptyCells();

		List<String[]> result = this.parser.parse(content, ';');

		assertEquals(2, result.size());
		assertEquals("", result.get(1)[1]);
	}

	@Test
	void given_excel_with_boolean_values_then_parse_correctly() throws InvalidCsvException, IOException {
		byte[] content = createExcelFileWithBooleanValue();

		List<String[]> result = this.parser.parse(content, ';');

		assertEquals(2, result.size());
		assertEquals("true", result.get(1)[0]);
	}

	@Test
	void given_invalid_content_then_throw_exception() {
		byte[] content = "not an excel file".getBytes();

		assertThrows(InvalidCsvException.class, () -> this.parser.parse(content, ';'));
	}

	@Test
	void given_empty_excel_then_return_empty_list() throws InvalidCsvException, IOException {
		byte[] content = createEmptyExcelFile();

		List<String[]> result = this.parser.parse(content, ';');

		assertEquals(0, result.size());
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

