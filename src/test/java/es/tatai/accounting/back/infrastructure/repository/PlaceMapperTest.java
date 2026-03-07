package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.model.Place;
import es.tatai.accounting.back.infrastructure.entity.PlaceEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class PlaceMapperTest {

	@InjectMocks
	private PlaceMapper mapper;

	@Test
	void given_input_then_map_values() {
		Place place = this.mapper.map(
			new PlaceEntity()
				.setId(FakeUuid.uuid(7))
				.setName("::name::")
				.setLabel("::label::")
				.setCreatedAt(FakeClock.dateTime(3))
		);

		assertEquals(new Place(FakeUuid.uuid(7), "::name::", "::label::", FakeClock.dateTime(3)), place);
	}

}
