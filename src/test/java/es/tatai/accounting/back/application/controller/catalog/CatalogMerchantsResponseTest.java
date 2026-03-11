package es.tatai.accounting.back.application.controller.catalog;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CatalogMerchantsResponseTest {

	@Test
	void given_merchants_then_return_them() {
		List<CatalogMerchantResponse> merchants = Arrays.asList(
			new CatalogMerchantResponseBuilder().build(3),
			new CatalogMerchantResponseBuilder().build(7)
		);
		CatalogMerchantsResponse response = new CatalogMerchantsResponse(merchants);

		assertEquals(merchants, response.merchants());
	}

}
