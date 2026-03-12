package es.tatai.obolus.back.infrastructure.entity;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;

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


