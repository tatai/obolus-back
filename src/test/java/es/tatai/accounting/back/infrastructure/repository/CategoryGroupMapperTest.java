package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.model.CategoryGroup;
import es.tatai.accounting.back.infrastructure.entity.CategoryGroupEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CategoryGroupMapperTest {

	@InjectMocks
	private CategoryGroupMapper mapper;

	@Test
	void given_input_then_map_values() {
		CategoryGroup categoryGroup = this.mapper.map(
			new CategoryGroupEntity()
				.setId(FakeUuid.uuid(7))
				.setName("::name::")
				.setCreatedAt(FakeClock.dateTime(3))
		);

		assertEquals(new CategoryGroup(FakeUuid.uuid(7), "::name::", FakeClock.dateTime(3)), categoryGroup);
	}

}

