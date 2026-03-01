package es.tatai.accounting.back.domain.model;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CategoryTest {

	@Test
	void given_values_then_return_them() {
		Category category = new Category(
			FakeUuid.uuid(4),
			"::name::",
			"::label::",
			new CategoryGroupBuilder().build(3),
			FakeClock.dateTime(5)
		);

		assertEquals(FakeUuid.uuid(4), category.id());
		assertEquals("::name::", category.name());
		assertEquals("::label::", category.label());
		assertEquals(new CategoryGroupBuilder().build(3), category.categoryGroup());
		assertEquals(FakeClock.dateTime(5), category.createdAt());
	}

}

