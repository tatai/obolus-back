package es.tatai.obolus.back.application.controller.category;

import es.tatai.obolus.back.application.request.CategoryGroupOnRequest;
import es.tatai.obolus.back.application.request.OnRequestStatus;
import es.tatai.obolus.back.domain.model.CategoryGroupBuilder;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CategoryCreateRequestTest {

	@Test
	void given_values_then_return_name() {
		CategoryCreateRequest request = new CategoryCreateRequest()
			.setName("::name::")
			.setCategoryGroup(CategoryGroupOnRequest.available(new CategoryGroupBuilder().build(4)));

		assertEquals("::name::", request.getName());
	}

	@Test
	void given_values_then_return_category_group() {
		CategoryCreateRequest request = new CategoryCreateRequest()
			.setName("::name::")
			.setCategoryGroup(CategoryGroupOnRequest.available(new CategoryGroupBuilder().build(9)));

		assertEquals(OnRequestStatus.AVAILABLE, request.getCategoryGroup().getStatus());
		assertEquals(new CategoryGroupBuilder().build(9), request.getCategoryGroup().get());
	}

}
