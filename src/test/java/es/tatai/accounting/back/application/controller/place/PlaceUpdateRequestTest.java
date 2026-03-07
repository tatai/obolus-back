package es.tatai.accounting.back.application.controller.place;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class PlaceUpdateRequestTest {

	@Test
	void given_values_then_return_them() {
		PlaceUpdateRequest request = new PlaceUpdateRequest().setName("::name::").setLabel("::label::");

		assertEquals("::name::", request.getName());
		assertEquals("::label::", request.getLabel());
	}

}
