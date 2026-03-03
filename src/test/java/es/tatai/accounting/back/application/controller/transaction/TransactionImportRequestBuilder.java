package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.application.request.ProductOnRequest;
import es.tatai.accounting.back.domain.model.ProductBuilder;

public class TransactionImportRequestBuilder extends Builder<TransactionImportRequest> {

	@Override
	public TransactionImportRequest build(int seed) {
		return new TransactionImportRequest()
			.setProduct(ProductOnRequest.available(new ProductBuilder().build(seed)))
			.setFile("::file-" + seed + "::");
	}

}

