package es.tatai.obolus.back.domain.use_case.merchant;

import es.tatai.obolus.back.domain.model.Merchant;
import es.tatai.obolus.back.domain.model.MerchantBuilder;
import es.tatai.obolus.back.domain.model.MerchantFilterBuilder;
import es.tatai.obolus.back.domain.model.Page;
import es.tatai.obolus.back.domain.repository.MerchantRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ListMerchantsUseCaseTest {

	@InjectMocks
	private ListMerchantsUseCase useCase;

	@Mock
	private MerchantRepository merchantRepository;

	@Test
	void given_page_and_filter_then_count_merchants() {
		when(this.merchantRepository.count(any())).thenReturn(6L);

		this.useCase.execute(0, 20, new MerchantFilterBuilder().build(3));

		verify(this.merchantRepository).count(new MerchantFilterBuilder().build(3));
	}

	@Test
	void given_page_and_filter_then_find_merchants() {
		when(this.merchantRepository.count(any())).thenReturn(8L);

		this.useCase.execute(1, 20, new MerchantFilterBuilder().build(5));

		verify(this.merchantRepository).findAll(1, 20, new MerchantFilterBuilder().build(5));
	}

	@Test
	void given_page_and_filter_when_merchants_are_available_then_return_page_with_items() {
		when(this.merchantRepository.count(any())).thenReturn(35L);
		when(this.merchantRepository.findAll(anyInt(), anyInt(), any()))
			.thenReturn(Arrays.asList(
				new MerchantBuilder().build(2),
				new MerchantBuilder().build(4),
				new MerchantBuilder().build(6),
				new MerchantBuilder().build(8)
			));

		Page<Merchant> page = this.useCase.execute(3, 10, new MerchantFilterBuilder().build(7));

		assertEquals(
			new Page<>(
				Arrays.asList(
					new MerchantBuilder().build(2),
					new MerchantBuilder().build(4),
					new MerchantBuilder().build(6),
					new MerchantBuilder().build(8)
				),
				3,
				4,
				35L
			),
			page
		);
	}

	@Test
	void given_total_items_exactly_divisible_by_page_size_then_calculate_total_pages() {
		when(this.merchantRepository.count(any())).thenReturn(40L);

		Page<Merchant> result = this.useCase.execute(0, 20, new MerchantFilterBuilder().build(1));

		assertEquals(2, result.totalPages());
	}

	@Test
	void given_total_items_not_divisible_by_page_size_then_round_up_total_pages() {
		when(this.merchantRepository.count(any())).thenReturn(31L);

		Page<Merchant> result = this.useCase.execute(0, 10, new MerchantFilterBuilder().build(9));

		assertEquals(4, result.totalPages());
	}

	@Test
	void given_filter_when_there_are_no_elements_then_skip_loading_merchants() {
		when(this.merchantRepository.count(any())).thenReturn(0L);

		Page<Merchant> page = this.useCase.execute(4, 15, new MerchantFilterBuilder().build(6));

		verify(this.merchantRepository, times(0)).findAll(anyInt(), anyInt(), any());
		assertEquals(new Page<>(List.of(), 4, 0, 0), page);
	}

}
