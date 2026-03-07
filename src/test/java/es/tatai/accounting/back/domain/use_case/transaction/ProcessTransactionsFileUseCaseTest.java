package es.tatai.accounting.back.domain.use_case.transaction;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.exception.InvalidTabularDataException;
import es.tatai.accounting.back.domain.exception.ProjectConfigurationException;
import es.tatai.accounting.back.domain.model.CategoryPrediction;
import es.tatai.accounting.back.domain.model.CategoryPredictionBuilder;
import es.tatai.accounting.back.domain.model.NamePrediction;
import es.tatai.accounting.back.domain.model.NamePredictionResult;
import es.tatai.accounting.back.domain.model.NamePredictionResultBuilder;
import es.tatai.accounting.back.domain.model.ProductConfiguration;
import es.tatai.accounting.back.domain.model.ProductConfigurationBuilder;
import es.tatai.accounting.back.domain.model.ProjectFileConfiguration;
import es.tatai.accounting.back.domain.model.ProjectFileConfigurationBuilder;
import es.tatai.accounting.back.domain.model.TabularDataBuilder;
import es.tatai.accounting.back.domain.model.TransactionDraft;
import es.tatai.accounting.back.domain.model.TransactionDraftBuilder;
import es.tatai.accounting.back.domain.model.TransactionDraftPrediction;
import es.tatai.accounting.back.domain.repository.ProductRepository;
import es.tatai.accounting.back.domain.service.PredictionService;
import es.tatai.accounting.back.domain.service.TabularDataParser;
import es.tatai.accounting.back.domain.service.transaction_extractor.TransactionExtractor;
import es.tatai.accounting.back.domain.service.transaction_extractor.TransactionExtractorFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyChar;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProcessTransactionsFileUseCaseTest {

	@InjectMocks
	private ProcessTransactionsFileUseCase useCase;

	@Mock
	private ProductRepository productRepository;

	@Mock
	private TabularDataParser tabularDataParser;

	@Mock
	private TransactionExtractorFactory transactionExtractorFactory;

	@Mock
	private TransactionExtractor transactionExtractor;

	@Mock
	private PredictionService predictionService;

	@Test
	void given_file_then_load_configuration() throws ProjectConfigurationException, InvalidTabularDataException, IOException {
		when(this.productRepository.configuration(any()))
			.thenReturn(Optional.of(new ProductConfigurationBuilder().build(7)));
		when(this.transactionExtractorFactory.create(any())).thenReturn(this.transactionExtractor);

		this.useCase.execute(FakeUuid.uuid(5), "::file-content::".getBytes());

		verify(this.productRepository).configuration(FakeUuid.uuid(5));
	}

	@Test
	void given_file_when_configuration_is_not_available_then_expect_error() {
		assertThrows(
			ProjectConfigurationException.class,
			() -> this.useCase.execute(FakeUuid.uuid(7), "::file-content::".getBytes())
		);
	}

	@Test
	void given_file_when_configuration_is_available_then_extract_data() throws ProjectConfigurationException, InvalidTabularDataException, IOException {
		when(this.productRepository.configuration(any()))
			.thenReturn(Optional.of(new ProductConfiguration(
				FakeUuid.uuid(3),
				"::file-type::",
				new ProjectFileConfiguration(4, 3, 7, 2, "::date-format::", 't')
			)));
		when(this.transactionExtractorFactory.create(any())).thenReturn(this.transactionExtractor);

		this.useCase.execute(FakeUuid.uuid(1), "::file-content::".getBytes());

		verify(this.tabularDataParser).parse("::file-content::".getBytes(), 't');
	}

	@Test
	void given_file_when_data_is_not_parseable_then_expect_error() throws InvalidTabularDataException {
		when(this.productRepository.configuration(any()))
			.thenReturn(Optional.of(new ProductConfigurationBuilder().build(9)));
		when(this.tabularDataParser.parse(any(), anyChar())).thenThrow(InvalidTabularDataException.class);

		assertThrows(
			InvalidTabularDataException.class,
			() -> this.useCase.execute(FakeUuid.uuid(9), "::file-content::".getBytes())
		);
	}

	@Test
	void given_tabular_data_then_obtain_transaction_extractor() throws InvalidTabularDataException, ProjectConfigurationException, IOException {
		when(this.productRepository.configuration(any()))
			.thenReturn(Optional.of(new ProductConfigurationBuilder().build(5)));
		when(this.transactionExtractorFactory.create(any())).thenReturn(this.transactionExtractor);

		this.useCase.execute(FakeUuid.uuid(3), "::file-content::".getBytes());

		verify(this.transactionExtractorFactory).create(new ProjectFileConfigurationBuilder().build(5));
	}

	@Test
	void given_tabular_data_then_extract_transactions() throws InvalidTabularDataException, ProjectConfigurationException, IOException {
		when(this.productRepository.configuration(any()))
			.thenReturn(Optional.of(new ProductConfiguration(
				FakeUuid.uuid(1),
				"::file-type::",
				new ProjectFileConfigurationBuilder().build(3)
			)));
		when(this.tabularDataParser.parse(any(), anyChar())).thenReturn(new TabularDataBuilder().build(6));
		when(this.transactionExtractorFactory.create(any())).thenReturn(this.transactionExtractor);

		this.useCase.execute(FakeUuid.uuid(4), "::file-content::".getBytes());

		verify(this.transactionExtractor).extract(
			new TabularDataBuilder().build(6),
			new ProjectFileConfigurationBuilder().build(3)
		);
	}

	@Test
	void given_tabular_data_when_transactions_are_available_then_return_them_drafted() throws InvalidTabularDataException, ProjectConfigurationException, IOException {
		when(this.productRepository.configuration(any()))
			.thenReturn(Optional.of(new ProductConfigurationBuilder().build(5)));
		when(this.transactionExtractorFactory.create(any())).thenReturn(this.transactionExtractor);
		when(this.transactionExtractor.extract(any(), any(ProjectFileConfiguration.class)))
			.thenReturn(List.of(new TransactionDraftBuilder().build(3)));
		when(this.predictionService.name(any()))
			.thenReturn(new NamePredictionResultBuilder().build(2));
		when(this.predictionService.category(any()))
			.thenReturn(new CategoryPredictionBuilder().buildList(4));

		List<TransactionDraftPrediction> result = this.useCase.execute(FakeUuid.uuid(7), "::file-content::".getBytes());

		assertEquals(
			List.of(new TransactionDraftPrediction(
				Optional.of(FakeClock.date(3)),
				Optional.of("::text-3::"),
				Optional.of(BigDecimal.valueOf(0.03)),
				new NamePredictionResultBuilder().build(2),
				new CategoryPredictionBuilder().buildList(4)
			)),
			result
		);
	}

	@Test
	void given_transaction_with_text_then_request_name_prediction() throws InvalidTabularDataException, ProjectConfigurationException, IOException {
		when(this.productRepository.configuration(any()))
			.thenReturn(Optional.of(new ProductConfigurationBuilder().build(5)));
		when(this.transactionExtractorFactory.create(any())).thenReturn(this.transactionExtractor);
		when(this.transactionExtractor.extract(any(), any(ProjectFileConfiguration.class)))
			.thenReturn(List.of(new TransactionDraftBuilder().build(3)));
		when(this.predictionService.name(any()))
			.thenReturn(new NamePredictionResultBuilder().build(2));

		this.useCase.execute(FakeUuid.uuid(7), "::file-content::".getBytes());

		verify(this.predictionService).name("::text-3::");
	}

	@Test
	void given_transaction_with_text_when_name_predictions_available_then_request_category_prediction() throws InvalidTabularDataException, ProjectConfigurationException, IOException {
		when(this.productRepository.configuration(any()))
			.thenReturn(Optional.of(new ProductConfigurationBuilder().build(5)));
		when(this.transactionExtractorFactory.create(any())).thenReturn(this.transactionExtractor);
		when(this.transactionExtractor.extract(any(), any(ProjectFileConfiguration.class)))
			.thenReturn(List.of(new TransactionDraft(
				Optional.empty(),
				Optional.of("::text::"),
				Optional.empty()
			)));
		when(this.predictionService.name(any()))
			.thenReturn(new NamePredictionResult(
				List.of(
					new NamePrediction("::low-confidence::", BigDecimal.valueOf(0.3)),
					new NamePrediction("::high-confidence::", BigDecimal.valueOf(0.9))
				),
				List.of()
			));

		this.useCase.execute(FakeUuid.uuid(7), "::file-content::".getBytes());

		verify(this.predictionService).category("::high-confidence::");
	}

	@Test
	void given_transaction_without_text_then_return_empty_predictions() throws InvalidTabularDataException, ProjectConfigurationException, IOException {
		when(this.productRepository.configuration(any()))
			.thenReturn(Optional.of(new ProductConfigurationBuilder().build(5)));
		when(this.transactionExtractorFactory.create(any())).thenReturn(this.transactionExtractor);
		when(this.transactionExtractor.extract(any(), any(ProjectFileConfiguration.class)))
			.thenReturn(List.of(new TransactionDraft(
				Optional.of(FakeClock.date(2)),
				Optional.empty(),
				Optional.of(BigDecimal.valueOf(50.0))
			)));

		List<TransactionDraftPrediction> result = this.useCase.execute(FakeUuid.uuid(7), "::file-content::".getBytes());

		assertEquals(
			List.of(new TransactionDraftPrediction(
				Optional.of(FakeClock.date(2)),
				Optional.empty(),
				Optional.of(BigDecimal.valueOf(50.0)),
				new NamePredictionResult(List.of(), List.of()),
				List.of()
			)),
			result
		);
	}

	@Test
	void given_transaction_with_text_when_name_predictions_are_empty_then_skip_category_prediction() throws InvalidTabularDataException, ProjectConfigurationException, IOException {
		when(this.productRepository.configuration(any()))
			.thenReturn(Optional.of(new ProductConfigurationBuilder().build(5)));
		when(this.transactionExtractorFactory.create(any())).thenReturn(this.transactionExtractor);
		when(this.transactionExtractor.extract(any(), any(ProjectFileConfiguration.class)))
			.thenReturn(List.of(new TransactionDraftBuilder().build(3)));
		when(this.predictionService.name(any()))
			.thenReturn(new NamePredictionResult(List.of(), List.of()));

		this.useCase.execute(FakeUuid.uuid(7), "::file-content::".getBytes());

		verify(this.predictionService, never()).category(any());
	}

	@Test
	void given_predictions_when_available_then_return_transaction_draft_with_predictions() throws InvalidTabularDataException, ProjectConfigurationException, IOException {
		NamePredictionResult namePrediction = new NamePredictionResult(
			List.of(new NamePrediction("::label::", BigDecimal.valueOf(0.85))),
			List.of()
		);
		List<CategoryPrediction> categoryPredictions = List.of(
			new CategoryPrediction("::category::", BigDecimal.valueOf(0.72))
		);

		when(this.productRepository.configuration(any()))
			.thenReturn(Optional.of(new ProductConfigurationBuilder().build(5)));
		when(this.transactionExtractorFactory.create(any())).thenReturn(this.transactionExtractor);
		when(this.transactionExtractor.extract(any(), any(ProjectFileConfiguration.class)))
			.thenReturn(List.of(new TransactionDraft(
				Optional.of(FakeClock.date(1)),
				Optional.of("::text::"),
				Optional.of(BigDecimal.valueOf(99.99))
			)));
		when(this.predictionService.name(any())).thenReturn(namePrediction);
		when(this.predictionService.category(any())).thenReturn(categoryPredictions);

		List<TransactionDraftPrediction> result = this.useCase.execute(FakeUuid.uuid(7), "::file-content::".getBytes());

		assertEquals(
			List.of(new TransactionDraftPrediction(
				Optional.of(FakeClock.date(1)),
				Optional.of("::text::"),
				Optional.of(BigDecimal.valueOf(99.99)),
				namePrediction,
				categoryPredictions
			)),
			result
		);
	}

}
