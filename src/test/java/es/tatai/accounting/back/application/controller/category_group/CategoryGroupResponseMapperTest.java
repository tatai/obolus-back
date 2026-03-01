package es.tatai.accounting.back.application.controller.category_group;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.model.CategoryGroup;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CategoryGroupResponseMapperTest {

	@InjectMocks
	private CategoryGroupResponseMapper mapper;

	@Test
	void given_input_then_map_values() {
		CategoryGroupResponse response = this.mapper.map(
			new CategoryGroup(FakeUuid.uuid(7), "::name::", FakeClock.dateTime(3))
		);

		assertEquals(new CategoryGroupResponse(FakeUuid.uuid(7), "::name::"), response);
	}

}

