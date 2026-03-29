package es.tatai.obolus.back.application.controller.analytics;

import es.tatai.obolus.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CategoryMonthlyTotalCategoryGroupResponseTest {

	@Test
	void given_values_then_return_them() {
		CategoryMonthlyTotalCategoryGroupResponse response = new CategoryMonthlyTotalCategoryGroupResponse(
			FakeUuid.uuid(8),
			"::group-name::"
		);

		assertEquals(FakeUuid.uuid(8), response.id());
		assertEquals("::group-name::", response.name());
	}

}
