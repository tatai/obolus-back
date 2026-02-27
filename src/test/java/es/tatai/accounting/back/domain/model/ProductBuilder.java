package es.tatai.accounting.back.domain.model;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;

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

