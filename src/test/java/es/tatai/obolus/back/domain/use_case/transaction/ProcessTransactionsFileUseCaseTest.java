package es.tatai.obolus.back.domain.use_case.transaction;

import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.domain.exception.InvalidTabularDataException;
import es.tatai.obolus.back.domain.exception.ProjectConfigurationException;
import es.tatai.obolus.back.domain.model.CategoryPrediction;
import es.tatai.obolus.back.domain.model.CategoryPredictionBuilder;
import es.tatai.obolus.back.domain.model.NamePrediction;
import es.tatai.obolus.back.domain.model.NamePredictionResult;
import es.tatai.obolus.back.domain.model.NamePredictionResultBuilder;
import es.tatai.obolus.back.domain.model.ProductConfiguration;
import es.tatai.obolus.back.domain.model.ProductConfigurationBuilder;
import es.tatai.obolus.back.domain.model.ProjectFileConfiguration;
import es.tatai.obolus.back.domain.model.ProjectFileConfigurationBuilder;
import es.tatai.obolus.back.domain.model.TabularData;
import es.tatai.obolus.back.domain.model.TabularDataBuilder;
import es.tatai.obolus.back.domain.model.TransactionDraft;
import es.tatai.obolus.back.domain.model.TransactionDraftBuilder;
import es.tatai.obolus.back.domain.model.TransactionDraftPrediction;
import es.tatai.obolus.back.domain.repository.ProductRepository;
import es.tatai.obolus.back.domain.repository.TransactionRepository;
import es.tatai.obolus.back.domain.service.TabularDataParser;
import es.tatai.obolus.back.domain.service.TabularDataParserFactory;
import es.tatai.obolus.back.domain.service.transaction_extractor.TransactionExtractor;
import es.tatai.obolus.back.domain.service.transaction_extractor.TransactionExtractorFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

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
	private TabularDataParserFactory tabularDataParserFactory;

	@Mock
	private TabularDataParser tabularDataParser;

	@Mock
	private TransactionExtractorFactory transactionExtractorFactory;

	@Mock
	private TransactionExtractor transactionExtractor;

	@Mock
	private TransactionDraftPredictor transactionDraftPredictor;

	@Mock
	private TransactionRepository transactionRepository;

	@Test
	void given_file_then_load_configuration() throws ProjectConfigurationException, InvalidTabularDataException {
		when(this.productRepository.configuration(any()))
			.thenReturn(Optional.of(new ProductConfigurationBuilder().build(7)));
		when(this.tabularDataParserFactory.create(any())).thenReturn(this.tabularDataParser);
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
	void given_file_when_configuration_is_available_then_extract_data() throws ProjectConfigurationException, InvalidTabularDataException {
		when(this.productRepository.configuration(any()))
			.thenReturn(Optional.of(new ProductConfiguration(
				FakeUuid.uuid(3),
				"::file-type::",
				new ProjectFileConfiguration(4, 3, 7, 2, "::date-format::", 't')
			)));
		when(this.tabularDataParserFactory.create(any())).thenReturn(this.tabularDataParser);
		when(this.transactionExtractorFactory.create(any())).thenReturn(this.transactionExtractor);

		this.useCase.execute(FakeUuid.uuid(1), "::file-content::".getBytes());

		verify(this.tabularDataParser).parse("::file-content::".getBytes(), 't');
	}

	@Test
	void given_file_when_configuration_is_available_then_request_parser_by_file_type() throws ProjectConfigurationException, InvalidTabularDataException {
		when(this.productRepository.configuration(any()))
			.thenReturn(Optional.of(new ProductConfiguration(
				FakeUuid.uuid(5),
				"::file-type::",
				new ProjectFileConfigurationBuilder().build(2)
			)));
		when(this.tabularDataParserFactory.create(any())).thenReturn(this.tabularDataParser);
		when(this.transactionExtractorFactory.create(any())).thenReturn(this.transactionExtractor);

		this.useCase.execute(FakeUuid.uuid(6), "::file-content::".getBytes());

		verify(this.tabularDataParserFactory).create("::file-type::");
	}

	@Test
	void given_file_when_data_is_not_parseable_then_expect_error() throws InvalidTabularDataException {
		when(this.productRepository.configuration(any()))
			.thenReturn(Optional.of(new ProductConfigurationBuilder().build(9)));
		when(this.tabularDataParserFactory.create(any())).thenReturn(this.tabularDataParser);
		when(this.tabularDataParser.parse(any(), anyChar())).thenThrow(InvalidTabularDataException.class);

		assertThrows(
			InvalidTabularDataException.class,
			() -> this.useCase.execute(FakeUuid.uuid(9), "::file-content::".getBytes())
		);
	}

	@Test
	void given_tabular_data_then_obtain_transaction_extractor() throws InvalidTabularDataException, ProjectConfigurationException {
		when(this.productRepository.configuration(any()))
			.thenReturn(Optional.of(new ProductConfiguration(
				FakeUuid.uuid(5),
				"::file-type-5::",
				new ProjectFileConfiguration(5, 105, 205, 305, "::date-format-5::", 'F')
			)));
		when(this.tabularDataParserFactory.create(any())).thenReturn(this.tabularDataParser);
		when(this.transactionExtractorFactory.create(any())).thenReturn(this.transactionExtractor);

		this.useCase.execute(FakeUuid.uuid(3), "::file-content::".getBytes());

		verify(this.transactionExtractorFactory).create(new ProjectFileConfiguration(5, 105, 205, 305, "::date-format-5::", 'F'));
	}

	@Test
	void given_tabular_data_then_extract_transactions() throws InvalidTabularDataException, ProjectConfigurationException {
		TabularData parsedData = new TabularDataBuilder().build(6);
		when(this.productRepository.configuration(any()))
			.thenReturn(Optional.of(new ProductConfigurationBuilder().build(3)));
		when(this.tabularDataParserFactory.create(any())).thenReturn(this.tabularDataParser);
		when(this.tabularDataParser.parse(any(), anyChar())).thenReturn(parsedData);
		when(this.transactionExtractorFactory.create(any())).thenReturn(this.transactionExtractor);

		this.useCase.execute(FakeUuid.uuid(4), "::file-content::".getBytes());

		verify(this.transactionExtractor).extract(parsedData);
	}

	@Test
	void given_extracted_draft_then_enrich_it() throws InvalidTabularDataException, ProjectConfigurationException {
		when(this.productRepository.configuration(any()))
			.thenReturn(Optional.of(new ProductConfigurationBuilder().build(4)));
		when(this.tabularDataParserFactory.create(any())).thenReturn(this.tabularDataParser);
		when(this.transactionExtractorFactory.create(any())).thenReturn(this.transactionExtractor);
		when(this.transactionExtractor.extract(any())).thenReturn(List.of(new TransactionDraft(
			Optional.of(FakeClock.date(8)),
			Optional.of("::draft-text::"),
			Optional.of(BigDecimal.valueOf(30.0))
		)));
		when(this.transactionDraftPredictor.name(any())).thenReturn(new NamePredictionResult(List.of(), List.of()));

		this.useCase.execute(FakeUuid.uuid(6), "::file-content::".getBytes());

		verify(this.transactionDraftPredictor).name("::draft-text::");
	}

	@Test
	void given_name_prediction_then_request_category_enrichment() throws InvalidTabularDataException, ProjectConfigurationException {
		NamePredictionResult namePrediction = new NamePredictionResultBuilder().build(3);
		when(this.productRepository.configuration(any()))
			.thenReturn(Optional.of(new ProductConfigurationBuilder().build(2)));
		when(this.tabularDataParserFactory.create(any())).thenReturn(this.tabularDataParser);
		when(this.transactionExtractorFactory.create(any())).thenReturn(this.transactionExtractor);
		when(this.transactionExtractor.extract(any())).thenReturn(List.of(new TransactionDraftBuilder().build(5)));
		when(this.transactionDraftPredictor.name(any())).thenReturn(namePrediction);
		when(this.transactionDraftPredictor.category(any())).thenReturn(List.of());

		this.useCase.execute(FakeUuid.uuid(8), "::file-content::".getBytes());

		verify(this.transactionDraftPredictor).category(namePrediction);
	}

	@Test
	void given_transaction_without_text_then_return_empty_predictions() throws InvalidTabularDataException, ProjectConfigurationException {
		when(this.productRepository.configuration(any()))
			.thenReturn(Optional.of(new ProductConfigurationBuilder().build(6)));
		when(this.tabularDataParserFactory.create(any())).thenReturn(this.tabularDataParser);
		when(this.transactionExtractorFactory.create(any())).thenReturn(this.transactionExtractor);
		when(this.transactionExtractor.extract(any()))
			.thenReturn(List.of(new TransactionDraft(
				Optional.of(FakeClock.date(4)),
				Optional.empty(),
				Optional.of(BigDecimal.valueOf(30.0))
			)));

		List<TransactionDraftPrediction> result = this.useCase.execute(FakeUuid.uuid(2), "::file-content::".getBytes());

		assertEquals(
			List.of(new TransactionDraftPrediction(
				Optional.of(FakeClock.date(4)),
				Optional.empty(),
				Optional.of(BigDecimal.valueOf(30.0)),
				new NamePredictionResult(List.of(), List.of()),
				List.of(),
				false
			)),
			result
		);
	}

	@Test
	void given_predictions_then_build_transaction_draft_prediction() throws InvalidTabularDataException, ProjectConfigurationException {
		NamePredictionResult namePrediction = new NamePredictionResult(
			List.of(new NamePrediction(FakeUuid.uuid(9), "::name-label::", BigDecimal.valueOf(0.88))),
			List.of()
		);
		List<CategoryPrediction> categories = List.of(
			new CategoryPredictionBuilder().build(4)
		);
		when(this.productRepository.configuration(any()))
			.thenReturn(Optional.of(new ProductConfigurationBuilder().build(1)));
		when(this.tabularDataParserFactory.create(any())).thenReturn(this.tabularDataParser);
		when(this.transactionExtractorFactory.create(any())).thenReturn(this.transactionExtractor);
		when(this.transactionExtractor.extract(any()))
			.thenReturn(List.of(new TransactionDraft(
				Optional.of(FakeClock.date(6)),
				Optional.of("::text::"),
				Optional.of(BigDecimal.valueOf(75.0))
			)));
		when(this.transactionDraftPredictor.name(any())).thenReturn(namePrediction);
		when(this.transactionDraftPredictor.category(any())).thenReturn(categories);
		when(this.transactionRepository.exist(any())).thenReturn(true);

		List<TransactionDraftPrediction> result = this.useCase.execute(FakeUuid.uuid(3), "::file-content::".getBytes());

		assertEquals(
			List.of(new TransactionDraftPrediction(
				Optional.of(FakeClock.date(6)),
				Optional.of("::text::"),
				Optional.of(BigDecimal.valueOf(75.0)),
				namePrediction,
				categories,
				true
			)),
			result
		);
	}

	@Test
	void given_draft_with_all_fields_then_query_hash_in_database() throws InvalidTabularDataException, ProjectConfigurationException {
		TransactionDraft draft = new TransactionDraft(
			Optional.of(FakeClock.date(5)),
			Optional.of("::text::"),
			Optional.of(BigDecimal.valueOf(50.0))
		);
		when(this.productRepository.configuration(any()))
			.thenReturn(Optional.of(new ProductConfigurationBuilder().build(8)));
		when(this.tabularDataParserFactory.create(any())).thenReturn(this.tabularDataParser);
		when(this.transactionExtractorFactory.create(any())).thenReturn(this.transactionExtractor);
		when(this.transactionExtractor.extract(any())).thenReturn(List.of(draft));
		when(this.transactionDraftPredictor.name(any())).thenReturn(new NamePredictionResult(List.of(), List.of()));

		this.useCase.execute(FakeUuid.uuid(11), "::file-content::".getBytes());

		verify(this.transactionRepository).exist(draft);
	}

	@Test
	void given_draft_with_absent_field_then_skip_database_check() throws InvalidTabularDataException, ProjectConfigurationException {
		when(this.productRepository.configuration(any()))
			.thenReturn(Optional.of(new ProductConfigurationBuilder().build(3)));
		when(this.tabularDataParserFactory.create(any())).thenReturn(this.tabularDataParser);
		when(this.transactionExtractorFactory.create(any())).thenReturn(this.transactionExtractor);
		when(this.transactionExtractor.extract(any()))
			.thenReturn(List.of(new TransactionDraft(
				Optional.of(FakeClock.date(9)),
				Optional.empty(),
				Optional.of(BigDecimal.valueOf(20.0))
			)));

		this.useCase.execute(FakeUuid.uuid(13), "::file-content::".getBytes());

		verify(this.transactionRepository, never()).exist(any());
	}

}
