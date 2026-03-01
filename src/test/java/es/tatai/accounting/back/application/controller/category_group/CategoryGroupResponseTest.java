package es.tatai.accounting.back.application.controller.category_group;

import es.tatai.accounting.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CategoryGroupResponseTest {

	@Test
	void given_values_then_return_them() {
		CategoryGroupResponse response = new CategoryGroupResponse(FakeUuid.uuid(7), "::name::");

		assertEquals(FakeUuid.uuid(7), response.id());
		assertEquals("::name::", response.name());
	}

}

