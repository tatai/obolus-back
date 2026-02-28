package es.tatai.accounting.back.application.controller.product;

import es.tatai.accounting.back.application.controller.account.AccountResponseMapper;
import es.tatai.accounting.back.domain.model.Product;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ProductResponseMapper {

	private final AccountResponseMapper accountResponseMapper;

	public ProductResponse map(Product product) {
		return new ProductResponse(
			product.id(),
			product.name(),
			this.accountResponseMapper.map(product.account())
		);
	}

}

