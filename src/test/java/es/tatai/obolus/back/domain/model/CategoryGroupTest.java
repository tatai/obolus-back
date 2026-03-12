package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CategoryGroupTest {

	@Test
	void given_values_then_return_them() {
		CategoryGroup categoryGroup = new CategoryGroup(FakeUuid.uuid(4), "::name::", FakeClock.dateTime(5));

		assertEquals(FakeUuid.uuid(4), categoryGroup.id());
		assertEquals("::name::", categoryGroup.name());
		assertEquals(FakeClock.dateTime(5), categoryGroup.createdAt());
	}

}

