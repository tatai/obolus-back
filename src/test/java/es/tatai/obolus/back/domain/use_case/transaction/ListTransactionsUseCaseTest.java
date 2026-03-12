package es.tatai.obolus.back.domain.use_case.transaction;

import es.tatai.obolus.back.domain.model.Page;
import es.tatai.obolus.back.domain.model.Transaction;
import es.tatai.obolus.back.domain.model.TransactionBuilder;
import es.tatai.obolus.back.domain.model.TransactionDateFilterBuilder;
import es.tatai.obolus.back.domain.repository.TransactionRepository;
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
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ListTransactionsUseCaseTest {

	@InjectMocks
	private ListTransactionsUseCase useCase;

	@Mock
	private TransactionRepository transactionRepository;

	@Test
	void given_page_and_filter_then_count_transactions() {
		when(this.transactionRepository.count(any())).thenReturn(4L);

		this.useCase.execute(0, 10, new TransactionDateFilterBuilder().build(4));

		verify(this.transactionRepository).count(new TransactionDateFilterBuilder().build(4));
	}

	@Test
	void given_page_and_filter_then_find_transactions() {
		when(this.transactionRepository.count(any())).thenReturn(5L);

		this.useCase.execute(2, 10, new TransactionDateFilterBuilder().build(6));

		verify(this.transactionRepository).findAll(2, 10, new TransactionDateFilterBuilder().build(6));
	}

	@Test
	void given_page_and_filter_when_transactions_are_available_then_return_page_with_items() {
		when(this.transactionRepository.count(any())).thenReturn(25L);
		when(this.transactionRepository.findAll(anyInt(), anyInt(), any()))
			.thenReturn(Arrays.asList(
				new TransactionBuilder().build(1),
				new TransactionBuilder().build(2),
				new TransactionBuilder().build(3)
			));

		Page<Transaction> page = this.useCase.execute(7, 10, new TransactionDateFilterBuilder().build(8));

		assertEquals(
			new Page<>(
				Arrays.asList(
					new TransactionBuilder().build(1),
					new TransactionBuilder().build(2),
					new TransactionBuilder().build(3)
				),
				7,
				3,
				25L
			),
			page
		);
	}

	@Test
	void given_total_items_exactly_divisible_by_page_size_then_calculate_total_pages() {
		when(this.transactionRepository.count(any())).thenReturn(30L);

		Page<Transaction> result = this.useCase.execute(0, 10, new TransactionDateFilterBuilder().build(2));

		assertEquals(3, result.totalPages());
	}

	@Test
	void given_total_items_not_divisible_by_page_size_then_round_up_total_pages() {
		when(this.transactionRepository.count(any())).thenReturn(21L);

		Page<Transaction> result = this.useCase.execute(0, 10, new TransactionDateFilterBuilder().build(5));

		assertEquals(3, result.totalPages());
	}

	@Test
	void given_filter_when_there_are_no_elements_then_skip_loading_transactions() {
		when(this.transactionRepository.count(any())).thenReturn(0L);

		Page<Transaction> page = this.useCase.execute(6, 2, new TransactionDateFilterBuilder().build(9));

		verify(this.transactionRepository, times(0)).findAll(anyInt(), anyInt(), any());
		assertEquals(new Page<>(List.of(), 6, 0, 0), page);
	}

}


