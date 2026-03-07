package es.tatai.accounting.back.domain.model;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class PlaceTest {

	@Test
	void given_values_then_return_them() {
		Place place = new Place(FakeUuid.uuid(4), "::name::", "::label::", FakeClock.dateTime(5));

		assertEquals(FakeUuid.uuid(4), place.id());
		assertEquals("::name::", place.name());
		assertEquals("::label::", place.label());
		assertEquals(FakeClock.dateTime(5), place.createdAt());
	}

}
