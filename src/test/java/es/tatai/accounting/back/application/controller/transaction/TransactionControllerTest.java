package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.exception.InvalidCsvException;
import es.tatai.accounting.back.domain.model.CsvMappingConfiguration;
import es.tatai.accounting.back.domain.model.Transaction;
import es.tatai.accounting.back.domain.model.TransactionBuilder;
import es.tatai.accounting.back.domain.service.TabularDataParser;
import es.tatai.accounting.back.domain.service.TransactionExtractor;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.Base64;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TransactionControllerTest {

	@InjectMocks
	private TransactionController controller;

	@Mock
	private TabularDataParser tabularDataParser;

	@Mock
	private TransactionExtractor transactionExtractor;

	@Mock
	private TransactionResponseMapper transactionResponseMapper;

	@Test
	void given_request_then_decode_base64_and_parse_data() throws InvalidCsvException {
		String csvContent = "header;header\nvalue;value";
		String base64Content = Base64.getEncoder().encodeToString(csvContent.getBytes());
		when(this.tabularDataParser.parse(any(), eq(';'))).thenReturn(List.of());
		when(this.transactionExtractor.extract(any(), any())).thenReturn(List.of());

		this.controller.importTransactions(
			new TransactionImportRequest().setProductId(FakeUuid.uuid(3)).setFile(base64Content)
		);

		verify(this.tabularDataParser).parse(csvContent.getBytes(), ';');
	}

	@Test
	void given_tabular_data_then_extract_transactions() throws InvalidCsvException {
		String csvContent = "header;header\nvalue;value";
		String base64Content = Base64.getEncoder().encodeToString(csvContent.getBytes());
		List<String[]> parsedData = List.of(new String[]{"header", "header"}, new String[]{"value", "value"});
		when(this.tabularDataParser.parse(any(), eq(';'))).thenReturn(parsedData);
		when(this.transactionExtractor.extract(any(), any())).thenReturn(List.of());

		this.controller.importTransactions(
			new TransactionImportRequest().setProductId(FakeUuid.uuid(3)).setFile(base64Content)
		);

		verify(this.transactionExtractor).extract(eq(parsedData), any(CsvMappingConfiguration.class));
	}

	@Test
	void given_transactions_then_map_them() throws InvalidCsvException {
		String csvContent = "header";
		String base64Content = Base64.getEncoder().encodeToString(csvContent.getBytes());
		List<Transaction> transactions = Arrays.asList(
			new TransactionBuilder().build(1),
			new TransactionBuilder().build(2)
		);
		when(this.tabularDataParser.parse(any(), eq(';'))).thenReturn(List.of());
		when(this.transactionExtractor.extract(any(), any())).thenReturn(transactions);

		this.controller.importTransactions(
			new TransactionImportRequest().setProductId(FakeUuid.uuid(3)).setFile(base64Content)
		);

		verify(this.transactionResponseMapper).map(new TransactionBuilder().build(1));
		verify(this.transactionResponseMapper).map(new TransactionBuilder().build(2));
	}

	@Test
	void given_mapped_transactions_then_return_response() throws InvalidCsvException {
		String csvContent = "header";
		String base64Content = Base64.getEncoder().encodeToString(csvContent.getBytes());
		when(this.tabularDataParser.parse(any(), eq(';'))).thenReturn(List.of());
		when(this.transactionExtractor.extract(any(), any())).thenReturn(new TransactionBuilder().buildList(2));
		when(this.transactionResponseMapper.map(any()))
			.thenReturn(new TransactionResponseBuilder().build(5))
			.thenReturn(new TransactionResponseBuilder().build(6));

		ResponseEntity<TransactionImportResponse> response = this.controller.importTransactions(
			new TransactionImportRequest().setProductId(FakeUuid.uuid(3)).setFile(base64Content)
		);

		assertEquals(200, response.getStatusCode().value());
		assertEquals(
			new TransactionImportResponse(Arrays.asList(
				new TransactionResponseBuilder().build(5),
				new TransactionResponseBuilder().build(6)
			)),
			response.getBody()
		);
	}

	@Test
	void given_invalid_base64_then_throw_exception() {
		assertThrows(
			InvalidCsvException.class,
			() -> this.controller.importTransactions(
				new TransactionImportRequest().setProductId(FakeUuid.uuid(3)).setFile("::invalid-base64::")
			)
		);
	}

	@Test
	void given_tabular_data_parser_throws_exception_then_propagate_it() throws InvalidCsvException {
		String csvContent = "header";
		String base64Content = Base64.getEncoder().encodeToString(csvContent.getBytes());
		when(this.tabularDataParser.parse(any(), eq(';'))).thenThrow(new InvalidCsvException("::error::"));

		assertThrows(
			InvalidCsvException.class,
			() -> this.controller.importTransactions(
				new TransactionImportRequest().setProductId(FakeUuid.uuid(3)).setFile(base64Content)
			)
		);
	}

	@Test
	void given_transaction_extractor_throws_exception_then_propagate_it() throws InvalidCsvException {
		String csvContent = "header";
		String base64Content = Base64.getEncoder().encodeToString(csvContent.getBytes());
		when(this.tabularDataParser.parse(any(), eq(';'))).thenReturn(List.of());
		when(this.transactionExtractor.extract(any(), any())).thenThrow(new InvalidCsvException("::error::"));

		assertThrows(
			InvalidCsvException.class,
			() -> this.controller.importTransactions(
				new TransactionImportRequest().setProductId(FakeUuid.uuid(3)).setFile(base64Content)
			)
		);
	}

}
