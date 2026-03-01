package es.tatai.accounting.back.application.controller.category;

import es.tatai.accounting.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CategoryCreateRequestTest {

	@Test
	void given_values_then_return_them() {
		CategoryCreateRequest request = new CategoryCreateRequest()
			.setName("::name::")
			.setCategoryGroupId(FakeUuid.uuid(7));

		assertEquals("::name::", request.getName());
		assertEquals(FakeUuid.uuid(7), request.getCategoryGroupId());
	}

}

