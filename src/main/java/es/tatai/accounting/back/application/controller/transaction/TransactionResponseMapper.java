package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.domain.model.TransactionDraft;

public class TransactionResponseMapper {

	public TransactionDraftResponse map(TransactionDraft transactionDraft) {
		TransactionDraftResponse response = new TransactionDraftResponse();

		transactionDraft.date().ifPresent(response::setDate);
		transactionDraft.text().ifPresent(response::setText);
		transactionDraft.amount().ifPresent(response::setAmount);

		return response;
	}

}
