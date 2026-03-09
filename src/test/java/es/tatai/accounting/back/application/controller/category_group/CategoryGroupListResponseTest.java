package es.tatai.accounting.back.application.controller.category_group;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CategoryGroupListResponseTest {

	@Test
	void given_values_then_return_them() {
		CategoryGroupListResponse response = new CategoryGroupListResponse(new CategoryGroupResponseBuilder().buildList(
			5));

		assertEquals(new CategoryGroupResponseBuilder().buildList(5), response.categoryGroups());
	}

}

