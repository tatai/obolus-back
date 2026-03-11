package es.tatai.accounting.back.application.controller.catalog;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CatalogPlacesResponseTest {

	@Test
	void given_places_then_return_them() {
		List<CatalogPlaceResponse> places = Arrays.asList(
			new CatalogPlaceResponseBuilder().build(2),
			new CatalogPlaceResponseBuilder().build(8)
		);
		CatalogPlacesResponse response = new CatalogPlacesResponse(places);

		assertEquals(places, response.places());
	}

}
