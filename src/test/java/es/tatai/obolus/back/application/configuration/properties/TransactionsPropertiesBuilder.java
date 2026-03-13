package es.tatai.obolus.back.application.configuration.properties;

import es.tatai.obolus.back.Builder;

public class TransactionsPropertiesBuilder extends Builder<TransactionsProperties> {

	@Override
	public TransactionsProperties build(int seed) {
		return new TransactionsProperties().setPageSize(seed);
	}

}

