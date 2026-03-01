package es.tatai.accounting.back.infrastructure.entity;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CategoryEntityTest {

	@Test
	void given_values_then_return_them() {
		CategoryEntity category = new CategoryEntity()
			.setId(FakeUuid.uuid(5))
			.setName("::name::")
			.setLabel("::label::")
			.setCategoryGroupId(FakeUuid.uuid(7))
			.setCreatedAt(FakeClock.dateTime(8));

		assertEquals(FakeUuid.uuid(5), category.getId());
		assertEquals("::name::", category.getName());
		assertEquals("::label::", category.getLabel());
		assertEquals(FakeUuid.uuid(7), category.getCategoryGroupId());
		assertEquals(FakeClock.dateTime(8), category.getCreatedAt());
	}

}

