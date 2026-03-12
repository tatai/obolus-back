package es.tatai.obolus.back.application.controller.category;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

public class CategoryUpdateRequestBuilder extends Builder<CategoryUpdateRequest> {

	@Override
	public CategoryUpdateRequest build(int seed) {
		return new CategoryUpdateRequest().setName("::name-" + seed + "::").setCategoryGroupId(FakeUuid.uuid(seed));
	}

}

