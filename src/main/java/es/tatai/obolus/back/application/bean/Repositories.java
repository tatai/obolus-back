package es.tatai.obolus.back.application.bean;

import es.tatai.obolus.back.application.configuration.properties.AppProperties;
import es.tatai.obolus.back.domain.repository.AccountRepository;
import es.tatai.obolus.back.domain.repository.CategoryGroupRepository;
import es.tatai.obolus.back.domain.repository.CategoryRepository;
import es.tatai.obolus.back.domain.repository.MerchantRepository;
import es.tatai.obolus.back.domain.repository.PlaceRepository;
import es.tatai.obolus.back.domain.repository.ProductRepository;
import es.tatai.obolus.back.domain.repository.TransactionRepository;
import es.tatai.obolus.back.domain.service.LabelGenerator;
import es.tatai.obolus.back.domain.util.JsonHydrator;
import es.tatai.obolus.back.domain.util.Sha256Hasher;
import es.tatai.obolus.back.infrastructure.entity.AccountEntity;
import es.tatai.obolus.back.infrastructure.entity.CategoryEntity;
import es.tatai.obolus.back.infrastructure.entity.CategoryGroupEntity;
import es.tatai.obolus.back.infrastructure.entity.MerchantEntity;
import es.tatai.obolus.back.infrastructure.entity.PlaceEntity;
import es.tatai.obolus.back.infrastructure.entity.ProductEntity;
import es.tatai.obolus.back.infrastructure.entity.TransactionEntity;
import es.tatai.obolus.back.infrastructure.repository.AccountMapper;
import es.tatai.obolus.back.infrastructure.repository.CategoryGroupMapper;
import es.tatai.obolus.back.infrastructure.repository.CategoryMapper;
import es.tatai.obolus.back.infrastructure.repository.LocalAccountRepository;
import es.tatai.obolus.back.infrastructure.repository.LocalAccountRepositoryHelper;
import es.tatai.obolus.back.infrastructure.repository.LocalCategoryGroupRepository;
import es.tatai.obolus.back.infrastructure.repository.LocalCategoryGroupRepositoryHelper;
import es.tatai.obolus.back.infrastructure.repository.LocalCategoryRepository;
import es.tatai.obolus.back.infrastructure.repository.LocalMerchantRepository;
import es.tatai.obolus.back.infrastructure.repository.LocalMerchantRepositoryHelper;
import es.tatai.obolus.back.infrastructure.repository.LocalPlaceRepository;
import es.tatai.obolus.back.infrastructure.repository.LocalPlaceRepositoryHelper;
import es.tatai.obolus.back.infrastructure.repository.LocalProductRepository;
import es.tatai.obolus.back.infrastructure.repository.LocalTransactionRepository;
import es.tatai.obolus.back.infrastructure.repository.LocalTransactionRepositoryHelper;
import es.tatai.obolus.back.infrastructure.repository.MerchantMapper;
import es.tatai.obolus.back.infrastructure.repository.PlaceMapper;
import es.tatai.obolus.back.infrastructure.repository.ProductMapper;
import es.tatai.obolus.back.infrastructure.repository.TransactionMapper;
import es.tatai.obolus.back.infrastructure.service.LocalLabelGenerator;
import es.tatai.tools.database_query.Repository;
import jakarta.persistence.EntityManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

@Configuration
public class Repositories {

	@Bean
	public AccountRepository accountRepository(
		Repository<AccountEntity> accountEntityRepository,
		LocalAccountRepositoryHelper localAccountRepositoryHelper,
		AccountMapper accountMapper,
		Clock clock
	) {
		return new LocalAccountRepository(accountEntityRepository, localAccountRepositoryHelper, accountMapper, clock);
	}

	@Bean
	public Repository<AccountEntity> accountEntityRepository(EntityManager entityManager) {
		return new Repository<>(entityManager);
	}

	@Bean
	public LocalAccountRepositoryHelper localAccountRepositoryHelper(
		Repository<AccountEntity> accountEntityRepository,
		AccountMapper accountMapper
	) {
		return new LocalAccountRepositoryHelper(accountEntityRepository, accountMapper);
	}

	@Bean
	public ProductRepository productRepository(
		Repository<ProductEntity> productEntityRepository,
		Repository<AccountEntity> accountEntityRepository,
		ProductMapper productMapper,
		JsonHydrator jsonHydrator,
		Clock clock
	) {
		return new LocalProductRepository(
			productEntityRepository,
			accountEntityRepository,
			productMapper,
			jsonHydrator,
			clock
		);
	}

	@Bean
	public Repository<ProductEntity> productEntityRepository(EntityManager entityManager) {
		return new Repository<>(entityManager);
	}

	@Bean
	public CategoryGroupRepository categoryGroupRepository(
		Repository<CategoryGroupEntity> categoryGroupEntityRepository,
		LocalCategoryGroupRepositoryHelper localCategoryGroupRepositoryHelper,
		CategoryGroupMapper categoryGroupMapper,
		Clock clock
	) {
		return new LocalCategoryGroupRepository(
			categoryGroupEntityRepository,
			localCategoryGroupRepositoryHelper,
			categoryGroupMapper,
			clock
		);
	}

	@Bean
	public Repository<CategoryGroupEntity> categoryGroupEntityRepository(EntityManager entityManager) {
		return new Repository<>(entityManager);
	}

	@Bean
	public LocalCategoryGroupRepositoryHelper localCategoryGroupRepositoryHelper(
		Repository<CategoryGroupEntity> categoryGroupEntityRepository,
		CategoryGroupMapper categoryGroupMapper
	) {
		return new LocalCategoryGroupRepositoryHelper(categoryGroupEntityRepository, categoryGroupMapper);
	}

	@Bean
	public CategoryRepository categoryRepository(
		Repository<CategoryEntity> categoryEntityRepository,
		CategoryMapper categoryMapper,
		LabelGenerator labelGenerator,
		Clock clock
	) {
		return new LocalCategoryRepository(
			categoryEntityRepository,
			categoryMapper,
			labelGenerator,
			clock
		);
	}

	@Bean
	public Repository<CategoryEntity> categoryEntityRepository(EntityManager entityManager) {
		return new Repository<>(entityManager);
	}

	@Bean
	public LabelGenerator labelGenerator() {
		return new LocalLabelGenerator();
	}

	@Bean
	public MerchantRepository merchantRepository(
		Repository<MerchantEntity> merchantEntityRepository,
		LocalMerchantRepositoryHelper localMerchantRepositoryHelper,
		MerchantMapper merchantMapper,
		LabelGenerator labelGenerator,
		Clock clock
	) {
		return new LocalMerchantRepository(
			merchantEntityRepository,
			localMerchantRepositoryHelper,
			merchantMapper,
			labelGenerator,
			clock
		);
	}

	@Bean
	public Repository<MerchantEntity> merchantEntityRepository(EntityManager entityManager) {
		return new Repository<>(entityManager);
	}

	@Bean
	public LocalMerchantRepositoryHelper localMerchantRepositoryHelper(
		Repository<MerchantEntity> merchantEntityRepository,
		MerchantMapper merchantMapper
	) {
		return new LocalMerchantRepositoryHelper(merchantEntityRepository, merchantMapper);
	}

	@Bean
	public PlaceRepository placeRepository(
		Repository<PlaceEntity> placeEntityRepository,
		LocalPlaceRepositoryHelper localPlaceRepositoryHelper,
		PlaceMapper placeMapper,
		LabelGenerator labelGenerator,
		Clock clock
	) {
		return new LocalPlaceRepository(
			placeEntityRepository,
			localPlaceRepositoryHelper,
			placeMapper,
			labelGenerator,
			clock
		);
	}

	@Bean
	public Repository<PlaceEntity> placeEntityRepository(EntityManager entityManager) {
		return new Repository<>(entityManager);
	}

	@Bean
	public LocalPlaceRepositoryHelper localPlaceRepositoryHelper(
		Repository<PlaceEntity> placeEntityRepository,
		PlaceMapper placeMapper
	) {
		return new LocalPlaceRepositoryHelper(placeEntityRepository, placeMapper);
	}

	@Bean
	public TransactionRepository transactionRepository(
		Repository<TransactionEntity> transactionEntityRepository,
		LocalTransactionRepositoryHelper localTransactionRepositoryHelper,
		TransactionMapper transactionMapper,
		Sha256Hasher sha256Hasher,
		Clock clock,
		AppProperties appProperties
	) {
		return new LocalTransactionRepository(
			transactionEntityRepository,
			localTransactionRepositoryHelper,
			transactionMapper,
			sha256Hasher,
			clock,
			appProperties.getTraining().getMaxNamesRepetitions(),
			appProperties.getTraining().getMaxCategoriesRepetitions()
		);
	}

	@Bean
	public Repository<TransactionEntity> transactionEntityRepository(EntityManager entityManager) {
		return new Repository<>(entityManager);
	}

	@Bean
	public LocalTransactionRepositoryHelper localTransactionRepositoryHelper(
		Repository<TransactionEntity> transactionEntityRepository,
		TransactionMapper transactionMapper
	) {
		return new LocalTransactionRepositoryHelper(transactionEntityRepository, transactionMapper);
	}

}
