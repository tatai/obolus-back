package es.tatai.accounting.back.application.controller.category_group;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CategoryGroupUpdateRequestTest {

	@Test
	void given_values_then_return_them() {
		CategoryGroupUpdateRequest request = new CategoryGroupUpdateRequest().setName("::name::");

		assertEquals("::name::", request.getName());
	}

}

