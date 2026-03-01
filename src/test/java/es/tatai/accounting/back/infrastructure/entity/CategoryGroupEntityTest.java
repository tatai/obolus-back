package es.tatai.accounting.back.infrastructure.entity;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CategoryGroupEntityTest {

	@Test
	void given_values_then_return_them() {
		CategoryGroupEntity categoryGroup = new CategoryGroupEntity()
			.setId(FakeUuid.uuid(5))
			.setName("::name::")
			.setCreatedAt(FakeClock.dateTime(8));

		assertEquals(FakeUuid.uuid(5), categoryGroup.getId());
		assertEquals("::name::", categoryGroup.getName());
		assertEquals(FakeClock.dateTime(8), categoryGroup.getCreatedAt());
	}

}

