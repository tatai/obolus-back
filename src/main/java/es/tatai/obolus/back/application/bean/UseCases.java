package es.tatai.obolus.back.application.bean;

import es.tatai.obolus.back.domain.repository.CategoryRepository;
import es.tatai.obolus.back.domain.repository.MerchantRepository;
import es.tatai.obolus.back.domain.repository.PlaceRepository;
import es.tatai.obolus.back.domain.repository.ProductRepository;
import es.tatai.obolus.back.domain.repository.TransactionRepository;
import es.tatai.obolus.back.domain.service.PredictionService;
import es.tatai.obolus.back.domain.service.TabularDataParserFactory;
import es.tatai.obolus.back.domain.service.transaction_extractor.TransactionExtractorFactory;
import es.tatai.obolus.back.domain.use_case.analytics.GetCategoryMonthlyTotalsUseCase;
import es.tatai.obolus.back.domain.use_case.merchant.ListMerchantsUseCase;
import es.tatai.obolus.back.domain.use_case.product.UpdateProductFileConfigurationUseCase;
import es.tatai.obolus.back.domain.use_case.transaction.ListTransactionsUseCase;
import es.tatai.obolus.back.domain.use_case.transaction.ProcessTransactionsFileUseCase;
import es.tatai.obolus.back.domain.use_case.transaction.TrainModelsUseCase;
import es.tatai.obolus.back.domain.use_case.transaction.TransactionDraftPredictor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCases {

	@Bean
	public ListMerchantsUseCase listMerchantsUseCase(MerchantRepository merchantRepository) {
		return new ListMerchantsUseCase(merchantRepository);
	}

	@Bean
	public GetCategoryMonthlyTotalsUseCase getCategoryMonthlyTotalsUseCase(
		TransactionRepository transactionRepository,
		CategoryRepository categoryRepository
	) {
		return new GetCategoryMonthlyTotalsUseCase(transactionRepository, categoryRepository);
	}

	@Bean
	public UpdateProductFileConfigurationUseCase updateProductFileConfigurationUseCase(ProductRepository productRepository) {
		return new UpdateProductFileConfigurationUseCase(productRepository);
	}

	@Bean
	public ListTransactionsUseCase listTransactionsUseCase(TransactionRepository transactionRepository) {
		return new ListTransactionsUseCase(transactionRepository);
	}

	@Bean
	public TransactionDraftPredictor transactionDraftPredictor(
		PredictionService predictionService,
		MerchantRepository merchantRepository,
		PlaceRepository placeRepository,
		CategoryRepository categoryRepository
	) {
		return new TransactionDraftPredictor(
			predictionService,
			merchantRepository,
			placeRepository,
			categoryRepository
		);
	}

	@Bean
	public TrainModelsUseCase trainModelsUseCase(
		TransactionRepository transactionRepository,
		MerchantRepository merchantRepository,
		PlaceRepository placeRepository,
		CategoryRepository categoryRepository,
		PredictionService predictionService
	) {
		return new TrainModelsUseCase(
			transactionRepository,
			merchantRepository,
			placeRepository,
			categoryRepository,
			predictionService
		);
	}

	@Bean
	public ProcessTransactionsFileUseCase processTransactionsFileUseCase(
		ProductRepository productRepository,
		TabularDataParserFactory tabularDataParserFactory,
		TransactionExtractorFactory transactionExtractorFactory,
		TransactionDraftPredictor transactionDraftPredictor,
		TransactionRepository transactionRepository
	) {
		return new ProcessTransactionsFileUseCase(
			productRepository,
			tabularDataParserFactory,
			transactionExtractorFactory,
			transactionDraftPredictor,
			transactionRepository
		);
	}

}
