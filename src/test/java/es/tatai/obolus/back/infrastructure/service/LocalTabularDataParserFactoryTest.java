package es.tatai.obolus.back.infrastructure.service;

import es.tatai.obolus.back.domain.service.TabularDataParser;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
class LocalTabularDataParserFactoryTest {

	@Mock
	private TabularDataParser csvTabularDataParser;

	@Mock
	private TabularDataParser excelTabularDataParser;

	@Test
	void given_csv_file_type_then_return_csv_parser() {
		LocalTabularDataParserFactory factory = new LocalTabularDataParserFactory(
			this.csvTabularDataParser,
			this.excelTabularDataParser
		);

		TabularDataParser result = factory.create("CSV");

		assertEquals(this.csvTabularDataParser, result);
	}

	@Test
	void given_xlsx_file_type_then_return_excel_parser() {
		LocalTabularDataParserFactory factory = new LocalTabularDataParserFactory(
			this.csvTabularDataParser,
			this.excelTabularDataParser
		);

		TabularDataParser result = factory.create("XLSX");

		assertEquals(this.excelTabularDataParser, result);
	}

	@Test
	void given_unknown_file_type_then_throw_exception() {
		LocalTabularDataParserFactory factory = new LocalTabularDataParserFactory(
			this.csvTabularDataParser,
			this.excelTabularDataParser
		);

		assertThrows(
			IllegalArgumentException.class,
			() -> factory.create("PDF")
		);
	}

}
