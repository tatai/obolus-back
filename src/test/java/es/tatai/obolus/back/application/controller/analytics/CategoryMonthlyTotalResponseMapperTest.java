package es.tatai.obolus.back.application.controller.analytics;

import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.domain.model.Category;
import es.tatai.obolus.back.domain.model.CategoryGroup;
import es.tatai.obolus.back.domain.model.CategoryMonthlyTotal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CategoryMonthlyTotalResponseMapperTest {

	@InjectMocks
	private CategoryMonthlyTotalResponseMapper mapper;

	@Test
	void given_total_then_map_to_response() {
		CategoryGroup group = new CategoryGroup(FakeUuid.uuid(6), "::group-name::", FakeClock.dateTime(2));
		Category category = new Category(
			FakeUuid.uuid(3),
			"::category-name::",
			"::label::",
			group,
			false,
			FakeClock.dateTime(9)
		);
		CategoryMonthlyTotal total = new CategoryMonthlyTotal(category, 2024, 7, BigDecimal.valueOf(920.00));

		CategoryMonthlyTotalResponse response = this.mapper.map(total);

		assertEquals(
			new CategoryMonthlyTotalResponse(
				new CategoryMonthlyTotalCategoryResponse(
					FakeUuid.uuid(3),
					"::category-name::",
					new CategoryMonthlyTotalCategoryGroupResponse(FakeUuid.uuid(6), "::group-name::"),
					false
				),
				2024,
				7,
				BigDecimal.valueOf(920.00)
			),
			response
		);
	}

}
