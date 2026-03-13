package es.tatai.obolus.back.domain.use_case.transaction;

import es.tatai.obolus.back.domain.exception.InvalidTabularDataException;
import es.tatai.obolus.back.domain.exception.ProjectConfigurationException;
import es.tatai.obolus.back.domain.model.CategoryLabelPrediction;
import es.tatai.obolus.back.domain.model.NameLabelPrediction;
import es.tatai.obolus.back.domain.model.NameLabelPredictionResult;
import es.tatai.obolus.back.domain.model.NamePredictionResult;
import es.tatai.obolus.back.domain.model.ProductConfiguration;
import es.tatai.obolus.back.domain.model.ProjectFileConfiguration;
import es.tatai.obolus.back.domain.model.TransactionDraft;
import es.tatai.obolus.back.domain.model.TransactionDraftPrediction;
import es.tatai.obolus.back.domain.repository.ProductRepository;
import es.tatai.obolus.back.domain.service.PredictionService;
import es.tatai.obolus.back.domain.service.TabularDataParser;
import es.tatai.obolus.back.domain.service.transaction_extractor.TransactionExtractorFactory;
import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
public class ProcessTransactionsFileUseCase {

	private final ProductRepository productRepository;
	private final TabularDataParser tabularDataParser;
	private final TransactionExtractorFactory transactionExtractorFactory;
	private final PredictionService predictionService;
	private final EnrichTransactionDraft enrichTransactionDraft;

	public List<TransactionDraftPrediction> execute(
		UUID productId,
		byte[] transactionsFileContent
	) throws ProjectConfigurationException, InvalidTabularDataException, IOException {
		ProductConfiguration configuration = this.productRepository.configuration(productId)
			.orElseThrow(() -> new ProjectConfigurationException("No configuration found for product " + productId));

		ProjectFileConfiguration fileConfiguration = configuration.fileConfiguration();

		List<TransactionDraft> drafts = this.transactionExtractorFactory.create(fileConfiguration)
			.extract(this.tabularDataParser.parse(transactionsFileContent, fileConfiguration.separator()));

		List<TransactionDraftPrediction> predictions = new ArrayList<>();
		for(TransactionDraft draft : drafts) {
			predictions.add(this.enrich(draft));
		}
		return predictions;
	}

	private TransactionDraftPrediction enrich(TransactionDraft draft) throws IOException {
		if(draft.text().isEmpty()) {
			return new TransactionDraftPrediction(
				draft.date(),
				draft.text(),
				draft.amount(),
				new NamePredictionResult(List.of(), List.of()),
				List.of()
			);
		}

		NameLabelPredictionResult nameLabelResult = this.predictionService.name(draft.text().get());

		List<CategoryLabelPrediction> categoryLabelPredictions;
		if(nameLabelResult.names().isEmpty()) {
			categoryLabelPredictions = List.of();
		}
		else {
			String label = nameLabelResult.names().stream()
				.max(Comparator.comparing(NameLabelPrediction::confidence))
				.get()
				.label();
			categoryLabelPredictions = this.predictionService.category(label);
		}

		return this.enrichTransactionDraft.enrich(draft, nameLabelResult, categoryLabelPredictions);
	}

}
