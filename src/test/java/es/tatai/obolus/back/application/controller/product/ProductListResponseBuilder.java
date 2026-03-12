package es.tatai.obolus.back.application.controller.product;

import es.tatai.obolus.back.Builder;

public class ProductListResponseBuilder extends Builder<ProductListResponse> {

	@Override
	public ProductListResponse build(int seed) {
		return new ProductListResponse(
			new ProductResponseBuilder().buildList(seed)
		);
	}

}

