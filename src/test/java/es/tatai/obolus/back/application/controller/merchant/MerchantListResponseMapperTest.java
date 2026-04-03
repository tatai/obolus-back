package es.tatai.obolus.back.application.controller.merchant;

import es.tatai.obolus.back.domain.model.Merchant;
import es.tatai.obolus.back.domain.model.MerchantBuilder;
import es.tatai.obolus.back.domain.model.Page;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MerchantListResponseMapperTest {

	@InjectMocks
	private MerchantListResponseMapper mapper;

	@Mock
	private MerchantResponseMapper merchantResponseMapper;

	@Test
	void given_page_then_map_each_merchant() {
		Page<Merchant> page = new Page<>(
			Arrays.asList(
				new MerchantBuilder().build(5),
				new MerchantBuilder().build(9)
			),
			0, 1, 2L
		);

		this.mapper.map(page);

		verify(this.merchantResponseMapper).map(new MerchantBuilder().build(5));
		verify(this.merchantResponseMapper).map(new MerchantBuilder().build(9));
	}

	@Test
	void given_page_then_return_mapped_response() {
		when(this.merchantResponseMapper.map(any()))
			.thenReturn(new MerchantResponseBuilder().build(3))
			.thenReturn(new MerchantResponseBuilder().build(7));

		MerchantListResponse response = this.mapper.map(
			new Page<>(new MerchantBuilder().buildList(2), 2, 6, 52L)
		);

		assertEquals(
			new MerchantListResponse(
				Arrays.asList(
					new MerchantResponseBuilder().build(3),
					new MerchantResponseBuilder().build(7)
				),
				2,
				6,
				52L
			),
			response
		);
	}

}
