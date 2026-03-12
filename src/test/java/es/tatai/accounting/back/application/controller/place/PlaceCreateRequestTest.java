package es.tatai.accounting.back.application.controller.place;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class PlaceCreateRequestTest {

	@Test
	void given_values_then_return_name() {
		PlaceCreateRequest request = new PlaceCreateRequest().setName("::name::");

		assertEquals("::name::", request.getName());
	}

}
