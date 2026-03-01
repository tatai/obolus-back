package es.tatai.accounting.back.application.controller.category;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeUuid;

public class CategoryCreateRequestBuilder extends Builder<CategoryCreateRequest> {

	@Override
	public CategoryCreateRequest build(int seed) {
		return new CategoryCreateRequest()
			.setName("::name-" + seed + "::")
			.setCategoryGroupId(FakeUuid.uuid(100 + seed));
	}

}

