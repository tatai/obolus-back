package es.tatai.accounting.back.application.bean;

import es.tatai.accounting.back.domain.repository.ProductRepository;
import es.tatai.accounting.back.domain.service.PredictionService;
import es.tatai.accounting.back.domain.service.TabularDataParser;
import es.tatai.accounting.back.domain.service.transaction_extractor.TransactionExtractorFactory;
import es.tatai.accounting.back.domain.use_case.transaction.ProcessTransactionsFileUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCases {

	@Bean
	public ProcessTransactionsFileUseCase processTransactionsFileUseCase(
		ProductRepository productRepository,
		TabularDataParser tabularDataParser,
		TransactionExtractorFactory transactionExtractorFactory,
		PredictionService predictionService
	) {
		return new ProcessTransactionsFileUseCase(
			productRepository,
			tabularDataParser,
			transactionExtractorFactory,
			predictionService
		);
	}

}
