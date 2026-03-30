package es.tatai.obolus.back.infrastructure.repository;

import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.Product;
import es.tatai.obolus.back.domain.model.ProductConfiguration;
import es.tatai.obolus.back.domain.model.ProjectFileConfiguration;
import es.tatai.obolus.back.domain.repository.ProductRepository;
import es.tatai.obolus.back.domain.util.HydrationException;
import es.tatai.obolus.back.domain.util.JsonHydrator;
import es.tatai.obolus.back.infrastructure.entity.AccountEntity;
import es.tatai.obolus.back.infrastructure.entity.AccountEntity_;
import es.tatai.obolus.back.infrastructure.entity.ProductEntity;
import es.tatai.obolus.back.infrastructure.entity.ProductEntity_;
import es.tatai.obolus.back.infrastructure.entity.ProjectFileConfigurationEntity;
import es.tatai.tools.database_query.Repository;
import es.tatai.tools.database_query.exception.QueryExecuteException;
import es.tatai.tools.database_query.exception.QueryInsertException;
import jakarta.persistence.Tuple;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.CriteriaUpdate;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Slf4j
public class LocalProductRepository implements ProductRepository {

	private final Repository<ProductEntity> productRepository;
	private final Repository<AccountEntity> accountRepository;
	private final ProductMapper productMapper;
	private final JsonHydrator jsonHydrator;
	private final Clock clock;

	@Override
	public List<Product> findAll() {
		List<Tuple> results = this.productRepository.execute(
			(CriteriaBuilder builder, CriteriaQuery<Tuple> query) -> {
				Root<ProductEntity> product = query.from(ProductEntity.class);
				Root<AccountEntity> account = query.from(AccountEntity.class);

				query.multiselect(product, account)
					.where(builder.equal(product.get(ProductEntity_.accountId), account.get(AccountEntity_.id)))
					.orderBy(builder.asc(product.get(ProductEntity_.name)));
			}
		);

		return results.stream()
			.map(tuple -> this.productMapper.map(
				tuple.get(0, ProductEntity.class),
				tuple.get(1, AccountEntity.class)
			))
			.toList();
	}

	@Override
	public Optional<Product> find(UUID id) {
		List<Tuple> results = this.productRepository.execute(
			(CriteriaBuilder builder, CriteriaQuery<Tuple> query) -> {
				Root<ProductEntity> product = query.from(ProductEntity.class);
				Root<AccountEntity> account = query.from(AccountEntity.class);

				query.multiselect(product, account)
					.where(
						builder.equal(product.get(ProductEntity_.id), id),
						builder.equal(product.get(ProductEntity_.accountId), account.get(AccountEntity_.id))
					);
			}
		);

		if(results.isEmpty()) {
			return Optional.empty();
		}

		Tuple tuple = results.getFirst();
		return Optional.of(this.productMapper.map(
			tuple.get(0, ProductEntity.class),
			tuple.get(1, AccountEntity.class)
		));
	}

	@Override
	public Optional<ProductConfiguration> configuration(UUID id) {
		return this.productRepository.fetchOne(
				(CriteriaBuilder builder, CriteriaQuery<Tuple> query) -> {
					Root<ProductEntity> product = query.from(ProductEntity.class);
					query
						.multiselect(
							product.get(ProductEntity_.id).alias("id"),
							product.get(ProductEntity_.fileType).alias("fileType"),
							product.get(ProductEntity_.fileConfiguration).alias("fileConfiguration")
						)
						.where(builder.equal(product.get(ProductEntity_.id), id));
				}
			)
			.map((Tuple tuple) -> {
					ProjectFileConfigurationEntity fileConfiguration;
					try {
						fileConfiguration = this.jsonHydrator.hydrate(
							tuple.get("fileConfiguration", String.class),
							ProjectFileConfigurationEntity.class
						);
					} catch(HydrationException e) {
						log.error("Cannot hydrate file configuration for product with id " + id, e);
						return null;
					}
					return new ProductConfiguration(
						tuple.get("id", UUID.class),
						tuple.get("fileType", String.class),
						new ProjectFileConfiguration(
							fileConfiguration.startRow(),
							fileConfiguration.dateColumn(),
							fileConfiguration.textColumn(),
							fileConfiguration.amountColumn(),
							fileConfiguration.separator(),
							Optional.ofNullable(fileConfiguration.feeColumn())
						)
					);
				}
			);
	}

	@Override
	public Product create(String name, UUID accountId) throws ResourceCreateException {
		ProductEntity productEntity;
		try {
			productEntity = this.productRepository.insert(
				new ProductEntity()
					.setName(name)
					.setAccountId(accountId)
					.setCreatedAt(LocalDateTime.now(this.clock))
			);
		} catch(QueryInsertException e) {
			throw new ResourceCreateException(e);
		}

		AccountEntity accountEntity = this.accountRepository.fetchOne(
			(CriteriaBuilder builder, CriteriaQuery<AccountEntity> query) -> {
				Root<AccountEntity> account = query.from(AccountEntity.class);
				query.where(builder.equal(account.get(AccountEntity_.id), accountId));
			},
			AccountEntity.class
		).orElseThrow(() -> new ResourceCreateException(new RuntimeException("Account not found")));

		return this.productMapper.map(productEntity, accountEntity);
	}

	@Override
	public Product update(
		UUID id,
		String name,
		UUID accountId
	) throws ResourceUpdateException, ResourceNotAvailableException {
		int affectedRows;
		try {
			affectedRows = this.productRepository.update(
				(CriteriaBuilder builder, CriteriaUpdate<ProductEntity> query) -> {
					Root<ProductEntity> product = query.from(ProductEntity.class);

					query.set(product.get(ProductEntity_.name), name)
						.set(product.get(ProductEntity_.accountId), accountId)
						.where(builder.equal(product.get(ProductEntity_.id), id));
				},
				ProductEntity.class
			);
		} catch(QueryExecuteException e) {
			throw new ResourceUpdateException(e);
		}

		if(affectedRows == 0) {
			throw new ResourceNotAvailableException("Cannot update any product with id " + id);
		}

		return this.find(id)
			.orElseThrow(() -> new ResourceNotAvailableException("Cannot load product with id " + id));
	}

	@Override
	public ProductConfiguration updateConfiguration(
		UUID id,
		String fileType,
		ProjectFileConfiguration fileConfiguration
	) throws ResourceUpdateException, ResourceNotAvailableException {
		String fileConfigurationJson;
		try {
			fileConfigurationJson = this.jsonHydrator.dehydrate(new ProjectFileConfigurationEntity(
				fileConfiguration.startRow(),
				fileConfiguration.dateColumn(),
				fileConfiguration.textColumn(),
				fileConfiguration.amountColumn(),
				fileConfiguration.separator(),
				fileConfiguration.feeColumn().orElse(null)
			));
		} catch(HydrationException e) {
			throw new ResourceUpdateException(e);
		}

		int affectedRows;
		try {
			affectedRows = this.productRepository.update(
				(CriteriaBuilder builder, CriteriaUpdate<ProductEntity> query) -> {
					Root<ProductEntity> product = query.from(ProductEntity.class);

					query.set(product.get(ProductEntity_.fileType), fileType)
						.set(product.get(ProductEntity_.fileConfiguration), fileConfigurationJson)
						.where(builder.equal(product.get(ProductEntity_.id), id));
				},
				ProductEntity.class
			);
		} catch(QueryExecuteException e) {
			throw new ResourceUpdateException(e);
		}

		if(affectedRows == 0) {
			throw new ResourceNotAvailableException("Cannot update configuration for product with id " + id);
		}

		return this.configuration(id)
			.orElseThrow(() -> new ResourceNotAvailableException("Cannot load configuration for product with id "
				+ id));
	}

	@Override
	public boolean isValid(UUID id) {
		return this.productRepository.count(
			(CriteriaBuilder builder, CriteriaQuery<Long> query) -> {
				Root<ProductEntity> product = query.from(ProductEntity.class);

				query.select(builder.count(product)).where(builder.equal(product.get(ProductEntity_.id), id));
			}
		) > 0;
	}

}

