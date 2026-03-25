package es.tatai.obolus.back.application.controller.category;

import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.application.controller.category_group.CategoryGroupResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

@ExtendWith(MockitoExtension.class)
class CategoryResponseTest {

	@Test
	void given_values_then_return_them() {
		CategoryResponse response = new CategoryResponse(
			FakeUuid.uuid(7),
			"::name::",
			new CategoryGroupResponse(FakeUuid.uuid(3), "::group-name::"),
			false
		);

		assertEquals(FakeUuid.uuid(7), response.id());
		assertEquals("::name::", response.name());
		assertEquals(new CategoryGroupResponse(FakeUuid.uuid(3), "::group-name::"), response.group());
		assertFalse(response.expense());
	}

}

