package es.tatai.obolus.back.domain.use_case.transaction;

import es.tatai.obolus.back.domain.model.Page;
import es.tatai.obolus.back.domain.model.Transaction;
import es.tatai.obolus.back.domain.model.TransactionDateFilter;
import es.tatai.obolus.back.domain.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class ListTransactionsUseCase {

	private final TransactionRepository transactionRepository;

	public Page<Transaction> execute(int page, int pageSize, TransactionDateFilter filter) {
		long totalItems = this.transactionRepository.count(filter);

		if(totalItems == 0) {
			return new Page<>(List.of(), page, 0, 0);
		}

		return new Page<>(
			this.transactionRepository.findAll(page, pageSize, filter),
			page,
			(int)Math.ceil((double)totalItems / pageSize),
			totalItems
		);
	}

}

