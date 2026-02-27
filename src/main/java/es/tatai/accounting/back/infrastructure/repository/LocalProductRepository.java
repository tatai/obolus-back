package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.domain.model.Product;
import es.tatai.accounting.back.domain.repository.ProductRepository;
import es.tatai.accounting.back.infrastructure.entity.AccountEntity;
import es.tatai.accounting.back.infrastructure.entity.AccountEntity_;
import es.tatai.accounting.back.infrastructure.entity.ProductEntity;
import es.tatai.accounting.back.infrastructure.entity.ProductEntity_;
import es.tatai.tools.database_query.Repository;
import jakarta.persistence.Tuple;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class LocalProductRepository implements ProductRepository {

	private final Repository<ProductEntity> productRepository;
	private final ProductMapper productMapper;

	@Override
	public List<Product> findAll() {
		List<Tuple> results = this.productRepository.execute(
			(CriteriaBuilder builder, CriteriaQuery<Tuple> query) -> {
				Root<ProductEntity> product = query.from(ProductEntity.class);
				Root<AccountEntity> account = query.from(AccountEntity.class);

				query.multiselect(product, account)
					.where(builder.equal(product.get(ProductEntity_.accountId), account.get(AccountEntity_.id)));
			}
		);

		return results.stream()
			.map(tuple -> this.productMapper.map(
				tuple.get(0, ProductEntity.class),
				tuple.get(1, AccountEntity.class)
			))
			.toList();
	}

}

