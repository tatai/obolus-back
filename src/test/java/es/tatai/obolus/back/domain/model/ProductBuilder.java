package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;

public class ProductBuilder extends Builder<Product> {

	@Override
	public Product build(int seed) {
		return new Product(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::",
			new AccountBuilder().build(seed),
			FakeClock.dateTime(seed)
		);
	}

}

