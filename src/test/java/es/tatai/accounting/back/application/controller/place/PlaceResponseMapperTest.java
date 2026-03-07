package es.tatai.accounting.back.application.controller.place;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.model.Place;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class PlaceResponseMapperTest {

	@InjectMocks
	private PlaceResponseMapper mapper;

	@Test
	void given_input_then_map_values() {
		PlaceResponse response = this.mapper.map(
			new Place(FakeUuid.uuid(7), "::name::", "::label::", FakeClock.dateTime(3))
		);

		assertEquals(new PlaceResponse(FakeUuid.uuid(7), "::name::", "::label::", FakeClock.dateTime(3)), response);
	}

}
