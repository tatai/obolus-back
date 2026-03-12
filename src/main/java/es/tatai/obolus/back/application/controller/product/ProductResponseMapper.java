package es.tatai.obolus.back.application.controller.product;

import es.tatai.obolus.back.application.controller.account.AccountResponseMapper;
import es.tatai.obolus.back.domain.model.Product;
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

