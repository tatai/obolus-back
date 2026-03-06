package es.tatai.accounting.back.infrastructure.entity;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;

public class ProductEntityBuilder extends Builder<ProductEntity> {

	@Override
	public ProductEntity build(int seed) {
		return new ProductEntity()
			.setId(FakeUuid.uuid(seed))
			.setName("::name-" + seed + "::")
			.setAccountId(FakeUuid.uuid(100 + seed))
			.setFileType("::file-type-" + seed + "::")
			.setFileConfiguration("::file-configuration-" + seed + "::")
			.setCreatedAt(FakeClock.dateTime(seed));
	}

}


