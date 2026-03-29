package es.tatai.obolus.back.application.controller.analytics;

import es.tatai.obolus.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CategoryMonthlyTotalCategoryResponseTest {

	@Test
	void given_values_then_return_them() {
		CategoryMonthlyTotalCategoryGroupResponse group = new CategoryMonthlyTotalCategoryGroupResponseBuilder().build(6);
		CategoryMonthlyTotalCategoryResponse response = new CategoryMonthlyTotalCategoryResponse(
			FakeUuid.uuid(2),
			"::category-name::",
			group,
			true
		);

		assertEquals(FakeUuid.uuid(2), response.id());
		assertEquals("::category-name::", response.name());
		assertEquals(group, response.group());
		assertEquals(true, response.expense());
	}

}
