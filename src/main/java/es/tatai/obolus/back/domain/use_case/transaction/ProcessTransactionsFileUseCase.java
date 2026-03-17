package es.tatai.obolus.back.domain.use_case.transaction;

import es.tatai.obolus.back.domain.exception.InvalidTabularDataException;
import es.tatai.obolus.back.domain.exception.ProjectConfigurationException;
import es.tatai.obolus.back.domain.model.CategoryPrediction;
import es.tatai.obolus.back.domain.model.NamePredictionResult;
import es.tatai.obolus.back.domain.model.ProductConfiguration;
import es.tatai.obolus.back.domain.model.TransactionDraft;
import es.tatai.obolus.back.domain.model.TransactionDraftPrediction;
import es.tatai.obolus.back.domain.repository.ProductRepository;
import es.tatai.obolus.back.domain.repository.TransactionRepository;
import es.tatai.obolus.back.domain.service.TabularDataParserFactory;
import es.tatai.obolus.back.domain.service.transaction_extractor.TransactionExtractorFactory;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
public class ProcessTransactionsFileUseCase {

	private final ProductRepository productRepository;
	private final TabularDataParserFactory tabularDataParserFactory;
	private final TransactionExtractorFactory transactionExtractorFactory;
	private final TransactionDraftPredictor transactionDraftPredictor;
	private final TransactionRepository transactionRepository;

	public List<TransactionDraftPrediction> execute(
		UUID productId,
		byte[] transactionsFileContent
	) throws ProjectConfigurationException, InvalidTabularDataException {
		ProductConfiguration configuration = this.productRepository.configuration(productId)
			.orElseThrow(() -> new ProjectConfigurationException("No configuration found for product " + productId));

		return this.transactionExtractorFactory.create(configuration.fileConfiguration())
			.extract(
				this.tabularDataParserFactory.create(configuration.fileType())
					.parse(transactionsFileContent, configuration.fileConfiguration().separator())
			)
			.stream()
			.map(this::enrich).toList();
	}

	private TransactionDraftPrediction enrich(TransactionDraft draft) {
		if(draft.text().isEmpty()) {
			return new TransactionDraftPrediction(
				draft.date(),
				draft.text(),
				draft.amount(),
				new NamePredictionResult(List.of(), List.of()),
				List.of(),
				false
			);
		}
		NamePredictionResult namePrediction = this.transactionDraftPredictor.name(draft.text().get());
		List<CategoryPrediction> categories = this.transactionDraftPredictor.category(namePrediction);

		return new TransactionDraftPrediction(
			draft.date(),
			draft.text(),
			draft.amount(),
			namePrediction,
			categories,
			draft.hasValidValues() && this.transactionRepository.exist(draft)
		);
	}

}
