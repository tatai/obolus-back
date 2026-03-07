package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.model.Merchant;
import es.tatai.accounting.back.infrastructure.entity.MerchantEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class MerchantMapperTest {

	@InjectMocks
	private MerchantMapper mapper;

	@Test
	void given_input_then_map_values() {
		Merchant merchant = this.mapper.map(
			new MerchantEntity()
				.setId(FakeUuid.uuid(7))
				.setName("::name::")
				.setLabel("::label::")
				.setCreatedAt(FakeClock.dateTime(3))
		);

		assertEquals(new Merchant(FakeUuid.uuid(7), "::name::", "::label::", FakeClock.dateTime(3)), merchant);
	}

}
