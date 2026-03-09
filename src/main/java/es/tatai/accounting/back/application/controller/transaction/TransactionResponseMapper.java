package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.domain.model.Transaction;

public class TransactionResponseMapper {

	public TransactionResponse map(Transaction transaction) {
		return new TransactionResponse(
			transaction.id(),
			transaction.date(),
			transaction.text(),
			transaction.amount(),
			transaction.merchantId(),
			transaction.placeId(),
			transaction.productId(),
			transaction.categoryId(),
			transaction.hash(),
			transaction.createdAt()
		);
	}

}
