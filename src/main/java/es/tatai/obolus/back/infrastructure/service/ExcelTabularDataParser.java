package es.tatai.obolus.back.infrastructure.service;

import es.tatai.obolus.back.domain.exception.InvalidTabularDataException;
import es.tatai.obolus.back.domain.model.TabularData;
import es.tatai.obolus.back.domain.model.TabularRow;
import es.tatai.obolus.back.domain.service.TabularDataParser;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.ByteArrayInputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class ExcelTabularDataParser implements TabularDataParser {

	private static final String DATE_FORMAT = "yyyy-MM-dd";

	@Override
	public TabularData parse(byte[] content, char separator) throws InvalidTabularDataException {
		TabularData.Builder dataBuilder = new TabularData.Builder();

		try(Workbook workbook = WorkbookFactory.create(new ByteArrayInputStream(content))) {
			Sheet sheet = workbook.getSheetAt(0);

			int rowIndex = 0;
			for(Row row : sheet) {
				int lastCellNum = row.getLastCellNum();
				if(lastCellNum < 0) {
					dataBuilder.addRow(new TabularRow(rowIndex++, new ArrayList<>()));
					continue;
				}

				List<String> rowData = new ArrayList<>(lastCellNum);
				for(int i = 0; i < lastCellNum; i++) {
					Cell cell = row.getCell(i);
					rowData.add(getCellValueAsString(cell));
				}
				dataBuilder.addRow(new TabularRow(rowIndex++, rowData));
			}
		} catch(Exception e) {
			throw new InvalidTabularDataException("Failed to parse Excel content", e);
		}

		return dataBuilder.build();
	}

	private String getCellValueAsString(Cell cell) {
		if(cell == null) {
			return "";
		}

		return switch(cell.getCellType()) {
			case STRING -> cell.getStringCellValue();
			case NUMERIC -> {
				if(DateUtil.isCellDateFormatted(cell)) {
					yield new SimpleDateFormat(DATE_FORMAT).format(cell.getDateCellValue());
				}
				double numericValue = cell.getNumericCellValue();
				if(numericValue == Math.floor(numericValue)) {
					yield String.valueOf((long)numericValue);
				}
				yield String.valueOf(numericValue);
			}
			case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
			case FORMULA -> evaluateFormula(cell);
			case BLANK -> "";
			default -> "";
		};
	}

	private String evaluateFormula(Cell cell) {
		return switch(cell.getCachedFormulaResultType()) {
			case STRING -> cell.getStringCellValue();
			case NUMERIC -> {
				if(DateUtil.isCellDateFormatted(cell)) {
					yield new SimpleDateFormat(DATE_FORMAT).format(cell.getDateCellValue());
				}
				double numericValue = cell.getNumericCellValue();
				if(numericValue == Math.floor(numericValue)) {
					yield String.valueOf((long)numericValue);
				}
				yield String.valueOf(numericValue);
			}
			case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
			default -> "";
		};
	}

}

