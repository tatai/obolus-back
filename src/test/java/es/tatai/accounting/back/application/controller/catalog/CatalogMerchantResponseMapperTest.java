package es.tatai.accounting.back.application.controller.catalog;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.model.Merchant;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CatalogMerchantResponseMapperTest {

	@InjectMocks
	private CatalogMerchantResponseMapper mapper;

	@Test
	void given_input_then_map_values() {
		CatalogMerchantResponse response = this.mapper.map(
			new Merchant(FakeUuid.uuid(4), "::name::", "::label::", FakeClock.dateTime(4))
		);

		assertEquals(new CatalogMerchantResponse(FakeUuid.uuid(4), "::name::"), response);
	}

}
