package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.exception.Base64EncodingException;
import es.tatai.accounting.back.domain.exception.InvalidTabularDataException;
import es.tatai.accounting.back.domain.exception.ProjectConfigurationException;
import es.tatai.accounting.back.domain.model.TransactionDraftPredictionBuilder;
import es.tatai.accounting.back.domain.use_case.transaction.ProcessTransactionsFileUseCase;
import es.tatai.accounting.back.domain.util.Base64Encoder;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.io.IOException;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TransactionControllerTest {

	@InjectMocks
	private TransactionController controller;

	@Mock
	private Base64Encoder base64Encoder;

	@Mock
	private ProcessTransactionsFileUseCase processTransactionsFileUseCase;

	@Mock
	private TransactionResponseMapper transactionResponseMapper;

	@Test
	void given_request_then_convert_file_content() throws InvalidTabularDataException, Base64EncodingException, ProjectConfigurationException, IOException {
		this.controller.importTransactions(new TransactionImportRequestBuilder().build(4).setFile("::file-content::"));

		verify(this.base64Encoder).decode("::file-content::");
	}

	@Test
	void given_request_when_file_is_available_then_extract_transactions() throws InvalidTabularDataException, Base64EncodingException, ProjectConfigurationException, IOException {
		when(this.base64Encoder.decode(any())).thenReturn("::file-content::".getBytes());

		this.controller.importTransactions(
			new TransactionImportRequestBuilder().build(5).setProductId(FakeUuid.uuid(3))
		);

		verify(this.processTransactionsFileUseCase).execute(FakeUuid.uuid(3), "::file-content::".getBytes());
	}

	@Test
	void given_transactions_then_create_responses() throws InvalidTabularDataException, Base64EncodingException, ProjectConfigurationException, IOException {
		when(this.processTransactionsFileUseCase.execute(any(), any()))
			.thenReturn(
				Arrays.asList(
					new TransactionDraftPredictionBuilder().build(5),
					new TransactionDraftPredictionBuilder().build(2)
				)
			);

		this.controller.importTransactions(new TransactionImportRequestBuilder().build(3));

		verify(this.transactionResponseMapper).map(new TransactionDraftPredictionBuilder().build(5));
		verify(this.transactionResponseMapper).map(new TransactionDraftPredictionBuilder().build(2));
	}

	@Test
	void given_mapped_transactions_then_return_response() throws InvalidTabularDataException, Base64EncodingException, ProjectConfigurationException, IOException {
		when(this.processTransactionsFileUseCase.execute(any(), any()))
			.thenReturn(new TransactionDraftPredictionBuilder().buildList(3));
		when(this.transactionResponseMapper.map(any()))
			.thenReturn(new TransactionResponseBuilder().build(5))
			.thenReturn(new TransactionResponseBuilder().build(8))
			.thenReturn(new TransactionResponseBuilder().build(6));

		ResponseEntity<TransactionImportResponse> response = this.controller.importTransactions(
			new TransactionImportRequestBuilder().build(2)
		);

		assertEquals(200, response.getStatusCode().value());
		assertEquals(
			new TransactionImportResponse(Arrays.asList(
				new TransactionResponseBuilder().build(5),
				new TransactionResponseBuilder().build(8),
				new TransactionResponseBuilder().build(6)
			)),
			response.getBody()
		);
	}

	@Test
	void given_invalid_base64_then_expect_error() throws Base64EncodingException {
		when(this.base64Encoder.decode("::invalid-base64::")).thenThrow(Base64EncodingException.class);

		assertThrows(
			Base64EncodingException.class,
			() -> this.controller.importTransactions(
				new TransactionImportRequestBuilder().build(8).setFile("::invalid-base64::")
			)
		);
	}

	@Test
	void given_tabular_data_when_has_invalid_data_then_expect_error() throws InvalidTabularDataException, Base64EncodingException, ProjectConfigurationException, IOException {
		when(this.processTransactionsFileUseCase.execute(any(), any())).thenThrow(InvalidTabularDataException.class);

		assertThrows(
			InvalidTabularDataException.class,
			() -> this.controller.importTransactions(new TransactionImportRequestBuilder().build(3))
		);
	}

	@Test
	void given_project_when_its_configuration_is_not_valid_then_expect_error() throws InvalidTabularDataException, Base64EncodingException, ProjectConfigurationException, IOException {
		when(this.processTransactionsFileUseCase.execute(any(), any())).thenThrow(ProjectConfigurationException.class);

		assertThrows(
			ProjectConfigurationException.class,
			() -> this.controller.importTransactions(new TransactionImportRequestBuilder().build(3))
		);
	}

	@Test
	void given_prediction_service_when_network_fails_then_expect_error() throws InvalidTabularDataException, Base64EncodingException, ProjectConfigurationException, IOException {
		when(this.processTransactionsFileUseCase.execute(any(), any())).thenThrow(IOException.class);

		assertThrows(
			IOException.class,
			() -> this.controller.importTransactions(new TransactionImportRequestBuilder().build(3))
		);
	}

}
