package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.application.configuration.properties.AppProperties;
import es.tatai.obolus.back.application.configuration.properties.TransactionsProperties;
import es.tatai.obolus.back.application.configuration.properties.TransactionsPropertiesBuilder;
import es.tatai.obolus.back.domain.exception.Base64EncodingException;
import es.tatai.obolus.back.domain.exception.InvalidTabularDataException;
import es.tatai.obolus.back.domain.exception.ProjectConfigurationException;
import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.Page;
import es.tatai.obolus.back.domain.model.Transaction;
import es.tatai.obolus.back.domain.model.TransactionBuilder;
import es.tatai.obolus.back.domain.model.TransactionCreateInput;
import es.tatai.obolus.back.domain.model.TransactionDraftPredictionBuilder;
import es.tatai.obolus.back.domain.model.TransactionFilter;
import es.tatai.obolus.back.domain.model.TransactionUpdateInput;
import es.tatai.obolus.back.domain.repository.TransactionRepository;
import es.tatai.obolus.back.domain.use_case.transaction.ListTransactionsUseCase;
import es.tatai.obolus.back.domain.use_case.transaction.ProcessTransactionsFileUseCase;
import es.tatai.obolus.back.domain.util.Base64Encoder;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TransactionControllerTest {

	@Nested
	class ListTransactions {
		@InjectMocks
		private TransactionController controller;

		@Mock
		private ListTransactionsUseCase listTransactionsUseCase;

		@Mock
		private TransactionListResponseMapper transactionListResponseMapper;

		@Mock
		private AppProperties appProperties;

		@Test
		void given_no_date_then_request_all_transactions() {
			when(this.appProperties.getTransactions())
				.thenReturn(new TransactionsPropertiesBuilder().build(5).setPageSize(50));
			when(this.listTransactionsUseCase.execute(anyInt(), anyInt(), any()))
				.thenReturn(new Page<>(new TransactionBuilder().buildList(6), 9, 3, 5));

			this.controller.list(0, null, null, null, null, null, null, null, null, null, null);

			verify(this.listTransactionsUseCase).execute(
				0,
				50,
				new TransactionFilter(
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty()
				)
			);
		}

		@Test
		void given_date_range_then_request_filtered_transactions() {
			when(this.appProperties.getTransactions())
				.thenReturn(new TransactionsPropertiesBuilder().build(5).setPageSize(25));
			when(this.listTransactionsUseCase.execute(anyInt(), anyInt(), any()))
				.thenReturn(new Page<>(new TransactionBuilder().buildList(2), 4, 6, 7));

			this.controller.list(
				2,
				FakeClock.date(3),
				FakeClock.date(103),
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null
			);

			verify(this.listTransactionsUseCase).execute(
				2,
				25,
				new TransactionFilter(
					Optional.of(FakeClock.date(3)),
					Optional.of(FakeClock.date(103)),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty()
				)
			);
		}

		@Test
		void given_description_filter_then_pass_it_to_use_case() {
			when(this.appProperties.getTransactions())
				.thenReturn(new TransactionsPropertiesBuilder().build(7).setPageSize(15));
			when(this.listTransactionsUseCase.execute(anyInt(), anyInt(), any()))
				.thenReturn(new Page<>(new TransactionBuilder().buildList(4), 1, 3, 8));

			this.controller.list(1, null, null, "::description::", null, null, null, null, null, null, null);

			verify(this.listTransactionsUseCase).execute(
				1,
				15,
				new TransactionFilter(
					Optional.empty(),
					Optional.empty(),
					Optional.of("::description::"),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty()
				)
			);
		}

		@Test
		void given_merchant_ids_filter_then_pass_it_to_use_case() {
			when(this.appProperties.getTransactions())
				.thenReturn(new TransactionsPropertiesBuilder().build(6).setPageSize(30));
			when(this.listTransactionsUseCase.execute(anyInt(), anyInt(), any()))
				.thenReturn(new Page<>(new TransactionBuilder().buildList(2), 0, 1, 5));

			this.controller.list(
				4,
				null,
				null,
				null,
				null,
				null,
				List.of(FakeUuid.uuid(11), FakeUuid.uuid(14)),
				null,
				null,
				null,
				null
			);

			verify(this.listTransactionsUseCase).execute(
				4,
				30,
				new TransactionFilter(
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.of(List.of(FakeUuid.uuid(11), FakeUuid.uuid(14))),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty()
				)
			);
		}

		@Test
		void given_place_ids_filter_then_pass_it_to_use_case() {
			when(this.appProperties.getTransactions())
				.thenReturn(new TransactionsPropertiesBuilder().build(8).setPageSize(35));
			when(this.listTransactionsUseCase.execute(anyInt(), anyInt(), any()))
				.thenReturn(new Page<>(new TransactionBuilder().buildList(3), 2, 4, 9));

			this.controller.list(
				5,
				null,
				null,
				null,
				null,
				null,
				null,
				List.of(FakeUuid.uuid(16), FakeUuid.uuid(19)),
				null,
				null,
				null
			);

			verify(this.listTransactionsUseCase).execute(
				5,
				35,
				new TransactionFilter(
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.of(List.of(FakeUuid.uuid(16), FakeUuid.uuid(19))),
					Optional.empty(),
					Optional.empty(),
					Optional.empty()
				)
			);
		}

		@Test
		void given_category_ids_filter_then_pass_it_to_use_case() {
			when(this.appProperties.getTransactions())
				.thenReturn(new TransactionsPropertiesBuilder().build(3).setPageSize(40));
			when(this.listTransactionsUseCase.execute(anyInt(), anyInt(), any()))
				.thenReturn(new Page<>(new TransactionBuilder().buildList(5), 6, 2, 14));

			this.controller.list(
				7,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				List.of(FakeUuid.uuid(22), FakeUuid.uuid(25)),
				null,
				null
			);

			verify(this.listTransactionsUseCase).execute(
				7,
				40,
				new TransactionFilter(
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.of(List.of(FakeUuid.uuid(22), FakeUuid.uuid(25))),
					Optional.empty(),
					Optional.empty()
				)
			);
		}

		@Test
		void given_product_ids_filter_then_pass_it_to_use_case() {
			when(this.appProperties.getTransactions())
				.thenReturn(new TransactionsPropertiesBuilder().build(1).setPageSize(55));
			when(this.listTransactionsUseCase.execute(anyInt(), anyInt(), any()))
				.thenReturn(new Page<>(new TransactionBuilder().buildList(4), 3, 7, 12));

			this.controller.list(
				8,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				List.of(FakeUuid.uuid(28), FakeUuid.uuid(31)),
				null
			);

			verify(this.listTransactionsUseCase).execute(
				8,
				55,
				new TransactionFilter(
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.of(List.of(FakeUuid.uuid(28), FakeUuid.uuid(31))),
					Optional.empty()
				)
			);
		}

		@Test
		void given_comment_filter_then_pass_it_to_use_case() {
			when(this.appProperties.getTransactions())
				.thenReturn(new TransactionsPropertiesBuilder().build(2).setPageSize(45));
			when(this.listTransactionsUseCase.execute(anyInt(), anyInt(), any()))
				.thenReturn(new Page<>(new TransactionBuilder().buildList(3), 5, 1, 10));

			this.controller.list(6, null, null, null, null, null, null, null, null, null, "::comment::");

			verify(this.listTransactionsUseCase).execute(
				6,
				45,
				new TransactionFilter(
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.of("::comment::")
				)
			);
		}

		@Test
		void given_amount_range_filter_then_pass_it_to_use_case() {
			when(this.appProperties.getTransactions())
				.thenReturn(new TransactionsPropertiesBuilder().build(9).setPageSize(20));
			when(this.listTransactionsUseCase.execute(anyInt(), anyInt(), any()))
				.thenReturn(new Page<>(new TransactionBuilder().buildList(3), 0, 2, 11));

			this.controller.list(
				3,
				null,
				null,
				null,
				BigDecimal.valueOf(10.00),
				BigDecimal.valueOf(500.00),
				null,
				null,
				null,
				null,
				null
			);

			verify(this.listTransactionsUseCase).execute(
				3,
				20,
				new TransactionFilter(
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.of(BigDecimal.valueOf(10.00)),
					Optional.of(BigDecimal.valueOf(500.00)),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty()
				)
			);
		}

		@Test
		void given_request_when_transactions_are_available_then_map_response() {
			when(this.appProperties.getTransactions()).thenReturn(new TransactionsPropertiesBuilder().build(4));
			when(this.listTransactionsUseCase.execute(anyInt(), anyInt(), any()))
				.thenReturn(new Page<>(new TransactionBuilder().buildList(2), 0, 1, 2L));

			this.controller.list(0, null, null, null, null, null, null, null, null, null, null);

			verify(this.transactionListResponseMapper)
				.map(new Page<>(new TransactionBuilder().buildList(2), 0, 1, 2L));
		}

		@Test
		void given_response_then_return_it() {
			when(this.appProperties.getTransactions()).thenReturn(new TransactionsProperties().setPageSize(10));
			when(this.listTransactionsUseCase.execute(anyInt(), anyInt(), any()))
				.thenReturn(new Page<>(List.of(), 9, 2, 6L));
			when(this.transactionListResponseMapper.map(any()))
				.thenReturn(new TransactionListResponseBuilder().build(5));

			ResponseEntity<TransactionListResponse> response = this.controller.list(
				0,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null
			);

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new TransactionListResponseBuilder().build(5), response.getBody());
		}
	}

	@Nested
	class ImportTransactions {
		@InjectMocks
		private TransactionController controller;

		@Mock
		private Base64Encoder base64Encoder;

		@Mock
		private ProcessTransactionsFileUseCase processTransactionsFileUseCase;

		@Mock
		private TransactionDraftResponseMapper transactionDraftResponseMapper;

		@Test
		void given_request_then_convert_file_content() throws InvalidTabularDataException, Base64EncodingException, ProjectConfigurationException {
			this.controller.importTransactions(
				new TransactionImportRequestBuilder().build(4).setFile("::file-content::")
			);

			verify(this.base64Encoder).decode("::file-content::");
		}

		@Test
		void given_request_when_file_is_available_then_extract_transactions() throws InvalidTabularDataException, Base64EncodingException, ProjectConfigurationException {
			when(this.base64Encoder.decode(any())).thenReturn("::file-content::".getBytes());

			this.controller.importTransactions(
				new TransactionImportRequestBuilder().build(5).setProductId(FakeUuid.uuid(3))
			);

			verify(this.processTransactionsFileUseCase).execute(FakeUuid.uuid(3), "::file-content::".getBytes());
		}

		@Test
		void given_transactions_then_create_responses() throws InvalidTabularDataException, Base64EncodingException, ProjectConfigurationException {
			when(this.processTransactionsFileUseCase.execute(any(), any()))
				.thenReturn(
					Arrays.asList(
						new TransactionDraftPredictionBuilder().build(5),
						new TransactionDraftPredictionBuilder().build(2)
					)
				);

			this.controller.importTransactions(new TransactionImportRequestBuilder().build(3));

			verify(this.transactionDraftResponseMapper).map(new TransactionDraftPredictionBuilder().build(5));
			verify(this.transactionDraftResponseMapper).map(new TransactionDraftPredictionBuilder().build(2));
		}

		@Test
		void given_mapped_transactions_then_return_response() throws InvalidTabularDataException, Base64EncodingException, ProjectConfigurationException {
			when(this.processTransactionsFileUseCase.execute(any(), any()))
				.thenReturn(new TransactionDraftPredictionBuilder().buildList(3));
			when(this.transactionDraftResponseMapper.map(any()))
				.thenReturn(new TransactionDraftResponseBuilder().build(5))
				.thenReturn(new TransactionDraftResponseBuilder().build(8))
				.thenReturn(new TransactionDraftResponseBuilder().build(6));

			ResponseEntity<TransactionImportResponse> response = this.controller.importTransactions(
				new TransactionImportRequestBuilder().build(2)
			);

			assertEquals(200, response.getStatusCode().value());
			assertEquals(
				new TransactionImportResponse(Arrays.asList(
					new TransactionDraftResponseBuilder().build(5),
					new TransactionDraftResponseBuilder().build(8),
					new TransactionDraftResponseBuilder().build(6)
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
		void given_tabular_data_when_has_invalid_data_then_expect_error() throws InvalidTabularDataException, Base64EncodingException, ProjectConfigurationException {
			when(this.processTransactionsFileUseCase.execute(any(), any()))
				.thenThrow(InvalidTabularDataException.class);

			assertThrows(
				InvalidTabularDataException.class,
				() -> this.controller.importTransactions(new TransactionImportRequestBuilder().build(3))
			);
		}

		@Test
		void given_project_when_its_configuration_is_not_valid_then_expect_error() throws InvalidTabularDataException, Base64EncodingException, ProjectConfigurationException {
			when(this.processTransactionsFileUseCase.execute(any(), any()))
				.thenThrow(ProjectConfigurationException.class);

			assertThrows(
				ProjectConfigurationException.class,
				() -> this.controller.importTransactions(new TransactionImportRequestBuilder().build(3))
			);
		}

	}

	@Nested
	class Detail {

		@InjectMocks
		private TransactionController controller;

		@Mock
		private TransactionResponseMapper transactionResponseMapper;

		@Test
		void given_transaction_then_map_response() {
			this.controller.detail(new TransactionBuilder().build(11));

			verify(this.transactionResponseMapper).map(new TransactionBuilder().build(11));
		}

		@Test
		void given_mapped_transaction_then_return_response() {
			when(this.transactionResponseMapper.map(any(Transaction.class)))
				.thenReturn(new TransactionResponseBuilder().build(13));

			ResponseEntity<TransactionResponse> response = this.controller.detail(new TransactionBuilder().build(14));

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new TransactionResponseBuilder().build(13), response.getBody());
		}

	}

	@Nested
	class Update {

		@InjectMocks
		private TransactionController controller;

		@Mock
		private TransactionRepository transactionRepository;

		@Mock
		private TransactionResponseMapper transactionResponseMapper;

		@Test
		void given_request_then_update_transaction() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.transactionRepository.update(any(), any())).thenReturn(new TransactionBuilder().build(20));

			this.controller.update(
				FakeUuid.uuid(18), new TransactionUpdateRequest()
					.setDate(FakeClock.date(19))
					.setText("::text::")
					.setAmount(BigDecimal.valueOf(75.00))
					.setMerchantId(FakeUuid.uuid(21))
					.setPlaceId(FakeUuid.uuid(22))
					.setComment("::comment::")
					.setProductId(FakeUuid.uuid(23))
					.setCategoryId(FakeUuid.uuid(24))
			);

			verify(this.transactionRepository).update(
				FakeUuid.uuid(18), new TransactionUpdateInput(
					FakeClock.date(19),
					"::text::",
					BigDecimal.valueOf(75.00),
					FakeUuid.uuid(21),
					Optional.of(FakeUuid.uuid(22)),
					FakeUuid.uuid(23),
					FakeUuid.uuid(24),
					Optional.of("::comment::")
				)
			);
		}

		@Test
		void given_updated_transaction_then_map_response() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.transactionRepository.update(any(), any())).thenReturn(new TransactionBuilder().build(25));

			this.controller.update(FakeUuid.uuid(26), new TransactionUpdateRequestBuilder().build(27));

			verify(this.transactionResponseMapper).map(new TransactionBuilder().build(25));
		}

		@Test
		void given_mapped_transaction_then_return_response() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.transactionRepository.update(any(), any())).thenReturn(new TransactionBuilder().build(28));
			when(this.transactionResponseMapper.map(any(Transaction.class)))
				.thenReturn(new TransactionResponseBuilder().build(29));

			ResponseEntity<TransactionResponse> response = this.controller.update(
				FakeUuid.uuid(30),
				new TransactionUpdateRequestBuilder().build(31)
			);

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new TransactionResponseBuilder().build(29), response.getBody());
		}

	}

	@Nested
	class Create {

		@InjectMocks
		private TransactionController controller;

		@Mock
		private TransactionRepository transactionRepository;

		@Mock
		private TransactionResponseMapper transactionResponseMapper;

		@Test
		void given_request_then_create_transaction() throws ResourceCreateException {
			when(this.transactionRepository.create(any()))
				.thenReturn(new TransactionBuilder().build(3));

			this.controller.create(new TransactionCreateRequest()
				.setDate(FakeClock.date(7))
				.setText("::text::")
				.setAmount(BigDecimal.valueOf(25.00))
				.setMerchantId(FakeUuid.uuid(1))
				.setPlaceId(FakeUuid.uuid(2))
				.setComment("::comment::")
				.setProductId(FakeUuid.uuid(3))
				.setCategoryId(FakeUuid.uuid(4))
			);

			verify(this.transactionRepository).create(new TransactionCreateInput(
				FakeClock.date(7),
				"::text::",
				BigDecimal.valueOf(25.00),
				FakeUuid.uuid(1),
				Optional.of(FakeUuid.uuid(2)),
				FakeUuid.uuid(3),
				FakeUuid.uuid(4),
				Optional.of("::comment::")
			));
		}

		@Test
		void given_request_when_transaction_is_created_then_map_response() throws ResourceCreateException {
			when(this.transactionRepository.create(any()))
				.thenReturn(new TransactionBuilder().build(7));

			this.controller.create(new TransactionCreateRequestBuilder().build(2));

			verify(this.transactionResponseMapper).map(new TransactionBuilder().build(7));
		}

		@Test
		void given_mapped_transaction_then_return_response() throws ResourceCreateException {
			when(this.transactionRepository.create(any()))
				.thenReturn(new TransactionBuilder().build(4));
			when(this.transactionResponseMapper.map(any(Transaction.class)))
				.thenReturn(new TransactionResponseBuilder().build(9));

			ResponseEntity<TransactionResponse> response = this.controller.create(
				new TransactionCreateRequestBuilder().build(1)
			);

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new TransactionResponseBuilder().build(9), response.getBody());
		}

		@Test
		void given_request_when_creation_fails_then_expect_error() throws ResourceCreateException {
			when(this.transactionRepository.create(any()))
				.thenThrow(ResourceCreateException.class);

			assertThrows(
				ResourceCreateException.class,
				() -> this.controller.create(new TransactionCreateRequestBuilder().build(6))
			);
		}

	}

}
