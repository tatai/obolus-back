package es.tatai.accounting.back.domain.use_case.transaction;

import es.tatai.accounting.back.domain.exception.InvalidTabularDataException;
import es.tatai.accounting.back.domain.exception.ProjectConfigurationException;
import es.tatai.accounting.back.domain.model.CategoryPrediction;
import es.tatai.accounting.back.domain.model.NamePrediction;
import es.tatai.accounting.back.domain.model.NamePredictionResult;
import es.tatai.accounting.back.domain.model.ProductConfiguration;
import es.tatai.accounting.back.domain.model.ProjectFileConfiguration;
import es.tatai.accounting.back.domain.model.TransactionDraft;
import es.tatai.accounting.back.domain.model.TransactionDraftPrediction;
import es.tatai.accounting.back.domain.repository.ProductRepository;
import es.tatai.accounting.back.domain.service.PredictionService;
import es.tatai.accounting.back.domain.service.TabularDataParser;
import es.tatai.accounting.back.domain.service.transaction_extractor.TransactionExtractorFactory;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

public class ProcessTransactionsFileUseCase {

	private final ProductRepository productRepository;
	private final TabularDataParser tabularDataParser;
	private final TransactionExtractorFactory transactionExtractorFactory;
	private final PredictionService predictionService;

	public ProcessTransactionsFileUseCase(
		ProductRepository productRepository,
		TabularDataParser tabularDataParser,
		TransactionExtractorFactory transactionExtractorFactory,
		PredictionService predictionService
	) {
		this.productRepository = productRepository;
		this.tabularDataParser = tabularDataParser;
		this.transactionExtractorFactory = transactionExtractorFactory;
		this.predictionService = predictionService;
	}

	public List<TransactionDraftPrediction> execute(
		UUID productId,
		byte[] transactionsFileContent
	) throws ProjectConfigurationException, InvalidTabularDataException, IOException {
		ProductConfiguration configuration = this.productRepository.configuration(productId)
			.orElseThrow(() -> new ProjectConfigurationException("No configuration found for product " + productId));

		ProjectFileConfiguration fileConfiguration = configuration.fileConfiguration();

		List<TransactionDraft> drafts = this.transactionExtractorFactory.create(fileConfiguration)
			.extract(
				this.tabularDataParser.parse(transactionsFileContent, fileConfiguration.separator()),
				fileConfiguration
			);

		List<TransactionDraftPrediction> predictions = new ArrayList<>();
		for (TransactionDraft draft : drafts) {
			predictions.add(enrich(draft));
		}
		return predictions;
	}

	private TransactionDraftPrediction enrich(TransactionDraft draft) throws IOException {
		if (draft.text().isEmpty()) {
			return new TransactionDraftPrediction(
				draft.date(),
				draft.text(),
				draft.amount(),
				new NamePredictionResult(List.of(), List.of()),
				List.of()
			);
		}

		NamePredictionResult namePrediction = this.predictionService.name(draft.text().get());

		List<CategoryPrediction> categoryPredictions;
		if (namePrediction.names().isEmpty()) {
			categoryPredictions = List.of();
		} else {
			String label = namePrediction.names().stream()
				.max(Comparator.comparing(NamePrediction::confidence))
				.get()
				.label();
			categoryPredictions = this.predictionService.category(label);
		}

		return new TransactionDraftPrediction(
			draft.date(),
			draft.text(),
			draft.amount(),
			namePrediction,
			categoryPredictions
		);
	}

}
