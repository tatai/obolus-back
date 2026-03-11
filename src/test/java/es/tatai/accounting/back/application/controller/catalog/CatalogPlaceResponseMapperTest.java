package es.tatai.accounting.back.application.controller.catalog;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.model.Place;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CatalogPlaceResponseMapperTest {

	@InjectMocks
	private CatalogPlaceResponseMapper mapper;

	@Test
	void given_input_then_map_values() {
		CatalogPlaceResponse response = this.mapper.map(
			new Place(FakeUuid.uuid(6), "::name::", "::label::", FakeClock.dateTime(6))
		);

		assertEquals(new CatalogPlaceResponse(FakeUuid.uuid(6), "::name::"), response);
	}

}
