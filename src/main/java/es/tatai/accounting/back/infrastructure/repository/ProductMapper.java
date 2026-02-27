package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.domain.model.Product;
import es.tatai.accounting.back.infrastructure.entity.AccountEntity;
import es.tatai.accounting.back.infrastructure.entity.ProductEntity;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ProductMapper {

	private final AccountMapper accountMapper;

	public Product map(ProductEntity productEntity, AccountEntity accountEntity) {
		return new Product(
			productEntity.getId(),
			productEntity.getName(),
			this.accountMapper.map(accountEntity),
			productEntity.getCreatedAt()
		);
	}

}

