package es.tatai.obolus.back.application.controller.category;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

public class CategoryCreateRequestBuilder extends Builder<CategoryCreateRequest> {

	@Override
	public CategoryCreateRequest build(int seed) {
		return new CategoryCreateRequest()
			.setName("::name-" + seed + "::")
			.setCategoryGroupId(FakeUuid.uuid(100 + seed));
	}

}

