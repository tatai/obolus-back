package es.tatai.accounting.back.application.controller.catalog;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.model.Account;
import es.tatai.accounting.back.domain.model.Product;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CatalogProductResponseMapperTest {

	@InjectMocks
	private CatalogProductResponseMapper mapper;

	@Test
	void given_input_then_map_values() {
		CatalogProductResponse response = this.mapper.map(
			new Product(
				FakeUuid.uuid(2),
				"::name::",
				new Account(FakeUuid.uuid(6), "::account::", FakeClock.dateTime(6)),
				FakeClock.dateTime(2)
			)
		);

		assertEquals(
			new CatalogProductResponse(FakeUuid.uuid(2), "::name::", new CatalogAccountResponse(FakeUuid.uuid(6), "::account::")),
			response
		);
	}

}
