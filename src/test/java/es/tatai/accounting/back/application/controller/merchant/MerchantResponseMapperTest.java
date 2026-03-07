package es.tatai.accounting.back.application.controller.merchant;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.model.Merchant;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class MerchantResponseMapperTest {

	@InjectMocks
	private MerchantResponseMapper mapper;

	@Test
	void given_input_then_map_values() {
		MerchantResponse response = this.mapper.map(
			new Merchant(FakeUuid.uuid(7), "::name::", "::label::", FakeClock.dateTime(3))
		);

		assertEquals(new MerchantResponse(FakeUuid.uuid(7), "::name::", "::label::", FakeClock.dateTime(3)), response);
	}

}
