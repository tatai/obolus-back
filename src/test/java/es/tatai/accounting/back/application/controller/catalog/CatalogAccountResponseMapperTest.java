package es.tatai.accounting.back.application.controller.catalog;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.model.Account;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CatalogAccountResponseMapperTest {

	@InjectMocks
	private CatalogAccountResponseMapper mapper;

	@Test
	void given_input_then_map_values() {
		CatalogAccountResponse response = this.mapper.map(
			new Account(FakeUuid.uuid(4), "::name::", FakeClock.dateTime(9))
		);

		assertEquals(new CatalogAccountResponse(FakeUuid.uuid(4), "::name::"), response);
	}

}
