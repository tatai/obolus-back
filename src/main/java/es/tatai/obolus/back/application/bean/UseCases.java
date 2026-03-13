package es.tatai.obolus.back.application.bean;

import es.tatai.obolus.back.domain.repository.CategoryRepository;
import es.tatai.obolus.back.domain.repository.MerchantRepository;
import es.tatai.obolus.back.domain.repository.PlaceRepository;
import es.tatai.obolus.back.domain.repository.ProductRepository;
import es.tatai.obolus.back.domain.repository.TransactionRepository;
import es.tatai.obolus.back.domain.service.PredictionService;
import es.tatai.obolus.back.domain.service.TabularDataParser;
import es.tatai.obolus.back.domain.service.transaction_extractor.TransactionExtractorFactory;
import es.tatai.obolus.back.domain.use_case.transaction.EnrichTransactionDraft;
import es.tatai.obolus.back.domain.use_case.transaction.ListTransactionsUseCase;
import es.tatai.obolus.back.domain.use_case.transaction.ProcessTransactionsFileUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCases {

	@Bean
	public ListTransactionsUseCase listTransactionsUseCase(TransactionRepository transactionRepository) {
		return new ListTransactionsUseCase(transactionRepository);
	}

	@Bean
	public EnrichTransactionDraft enrichTransactionDraft(
		MerchantRepository merchantRepository,
		PlaceRepository placeRepository,
		CategoryRepository categoryRepository
	) {
		return new EnrichTransactionDraft(merchantRepository, placeRepository, categoryRepository);
	}

	@Bean
	public ProcessTransactionsFileUseCase processTransactionsFileUseCase(
		ProductRepository productRepository,
		TabularDataParser tabularDataParser,
		TransactionExtractorFactory transactionExtractorFactory,
		PredictionService predictionService,
		EnrichTransactionDraft enrichTransactionDraft
	) {
		return new ProcessTransactionsFileUseCase(
			productRepository,
			tabularDataParser,
			transactionExtractorFactory,
			predictionService,
			enrichTransactionDraft
		);
	}

}
