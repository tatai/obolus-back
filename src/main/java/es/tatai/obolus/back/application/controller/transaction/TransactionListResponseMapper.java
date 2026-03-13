package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.domain.model.Page;
import es.tatai.obolus.back.domain.model.Transaction;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class TransactionListResponseMapper {

	private final TransactionResponseMapper transactionResponseMapper;

	public TransactionListResponse map(Page<Transaction> page) {
		return new TransactionListResponse(
			page.items().stream().map(this.transactionResponseMapper::map).toList(),
			page.page(),
			page.totalPages(),
			page.totalItems()
		);
	}

}

