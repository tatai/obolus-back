package es.tatai.obolus.back.application.controller.category;

import es.tatai.obolus.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CategoryUpdateRequestTest {

	@Test
	void given_values_then_return_name() {
		CategoryUpdateRequest request = new CategoryUpdateRequest().setName("::name::")
			.setCategoryGroupId(FakeUuid.uuid(3));

		assertEquals("::name::", request.getName());
	}

	@Test
	void given_values_then_return_category_group_id() {
		CategoryUpdateRequest request = new CategoryUpdateRequest().setName("::name::")
			.setCategoryGroupId(FakeUuid.uuid(7));

		assertEquals(FakeUuid.uuid(7), request.getCategoryGroupId());
	}

}

