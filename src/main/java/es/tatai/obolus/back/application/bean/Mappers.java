package es.tatai.obolus.back.application.bean;

import es.tatai.obolus.back.application.controller.account.AccountResponseMapper;
import es.tatai.obolus.back.application.controller.analytics.CategoryMonthlyTotalResponseMapper;
import es.tatai.obolus.back.application.controller.catalog.CatalogAccountResponseMapper;
import es.tatai.obolus.back.application.controller.catalog.CatalogCategoryGroupResponseMapper;
import es.tatai.obolus.back.application.controller.catalog.CatalogCategoryResponseMapper;
import es.tatai.obolus.back.application.controller.catalog.CatalogMerchantResponseMapper;
import es.tatai.obolus.back.application.controller.catalog.CatalogPlaceResponseMapper;
import es.tatai.obolus.back.application.controller.catalog.CatalogProductResponseMapper;
import es.tatai.obolus.back.application.controller.category.CategoryResponseMapper;
import es.tatai.obolus.back.application.controller.category_group.CategoryGroupResponseMapper;
import es.tatai.obolus.back.application.controller.merchant.MerchantListResponseMapper;
import es.tatai.obolus.back.application.controller.merchant.MerchantResponseMapper;
import es.tatai.obolus.back.application.controller.place.PlaceResponseMapper;
import es.tatai.obolus.back.application.controller.product.ProductFileConfigurationResponseMapper;
import es.tatai.obolus.back.application.controller.product.ProductResponseMapper;
import es.tatai.obolus.back.application.controller.transaction.TransactionDraftResponseMapper;
import es.tatai.obolus.back.application.controller.transaction.TransactionListResponseMapper;
import es.tatai.obolus.back.application.controller.transaction.TransactionResponseMapper;
import es.tatai.obolus.back.domain.repository.CategoryRepository;
import es.tatai.obolus.back.domain.repository.MerchantRepository;
import es.tatai.obolus.back.domain.repository.PlaceRepository;
import es.tatai.obolus.back.domain.repository.ProductRepository;
import es.tatai.obolus.back.infrastructure.repository.AccountMapper;
import es.tatai.obolus.back.infrastructure.repository.CategoryGroupMapper;
import es.tatai.obolus.back.infrastructure.repository.CategoryMapper;
import es.tatai.obolus.back.infrastructure.repository.MerchantMapper;
import es.tatai.obolus.back.infrastructure.repository.PlaceMapper;
import es.tatai.obolus.back.infrastructure.repository.ProductMapper;
import es.tatai.obolus.back.infrastructure.repository.TransactionMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Mappers {

	@Bean
	public CategoryMonthlyTotalResponseMapper categoryMonthlyTotalResponseMapper() {
		return new CategoryMonthlyTotalResponseMapper();
	}

	@Bean
	public AccountMapper accountMapper() {
		return new AccountMapper();
	}

	@Bean
	public ProductMapper productMapper(AccountMapper accountMapper) {
		return new ProductMapper(accountMapper);
	}

	@Bean
	public AccountResponseMapper accountResponseMapper() {
		return new AccountResponseMapper();
	}

	@Bean
	public ProductResponseMapper productResponseMapper(AccountResponseMapper accountResponseMapper) {
		return new ProductResponseMapper(accountResponseMapper);
	}

	@Bean
	public ProductFileConfigurationResponseMapper productFileConfigurationResponseMapper() {
		return new ProductFileConfigurationResponseMapper();
	}

	@Bean
	public CategoryGroupMapper categoryGroupMapper() {
		return new CategoryGroupMapper();
	}

	@Bean
	public CategoryGroupResponseMapper categoryGroupResponseMapper() {
		return new CategoryGroupResponseMapper();
	}

	@Bean
	public CategoryMapper categoryMapper(CategoryGroupMapper categoryGroupMapper) {
		return new CategoryMapper(categoryGroupMapper);
	}

	@Bean
	public CategoryResponseMapper categoryResponseMapper(CategoryGroupResponseMapper categoryGroupResponseMapper) {
		return new CategoryResponseMapper(categoryGroupResponseMapper);
	}

	@Bean
	public TransactionDraftResponseMapper transactionDraftResponseMapper() {
		return new TransactionDraftResponseMapper();
	}

	@Bean
	public TransactionResponseMapper transactionResponseMapper(
		MerchantRepository merchantRepository,
		PlaceRepository placeRepository,
		ProductRepository productRepository,
		CategoryRepository categoryRepository
	) {
		return new TransactionResponseMapper(
			merchantRepository,
			placeRepository,
			productRepository,
			categoryRepository
		);
	}

	@Bean
	public TransactionListResponseMapper transactionListResponseMapper(TransactionResponseMapper transactionResponseMapper) {
		return new TransactionListResponseMapper(transactionResponseMapper);
	}

	@Bean
	public MerchantMapper merchantMapper() {
		return new MerchantMapper();
	}

	@Bean
	public MerchantResponseMapper merchantResponseMapper() {
		return new MerchantResponseMapper();
	}

	@Bean
	public MerchantListResponseMapper merchantListResponseMapper(MerchantResponseMapper merchantResponseMapper) {
		return new MerchantListResponseMapper(merchantResponseMapper);
	}

	@Bean
	public PlaceMapper placeMapper() {
		return new PlaceMapper();
	}

	@Bean
	public PlaceResponseMapper placeResponseMapper() {
		return new PlaceResponseMapper();
	}

	@Bean
	public TransactionMapper transactionMapper() {
		return new TransactionMapper();
	}

	@Bean
	public CatalogAccountResponseMapper catalogAccountResponseMapper() {
		return new CatalogAccountResponseMapper();
	}

	@Bean
	public CatalogProductResponseMapper catalogProductResponseMapper() {
		return new CatalogProductResponseMapper();
	}

	@Bean
	public CatalogCategoryGroupResponseMapper catalogCategoryGroupResponseMapper() {
		return new CatalogCategoryGroupResponseMapper();
	}

	@Bean
	public CatalogCategoryResponseMapper catalogCategoryResponseMapper() {
		return new CatalogCategoryResponseMapper();
	}

	@Bean
	public CatalogMerchantResponseMapper catalogMerchantResponseMapper() {
		return new CatalogMerchantResponseMapper();
	}

	@Bean
	public CatalogPlaceResponseMapper catalogPlaceResponseMapper() {
		return new CatalogPlaceResponseMapper();
	}

}
