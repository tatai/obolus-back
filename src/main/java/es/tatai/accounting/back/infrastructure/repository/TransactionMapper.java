package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.domain.model.Transaction;
import es.tatai.accounting.back.infrastructure.entity.TransactionEntity;

public class TransactionMapper {

	public Transaction map(TransactionEntity entity) {
		return new Transaction(
			entity.getId(), entity.getDate(), entity.getText(), entity.getAmount(),
			entity.getMerchantId(), entity.getPlaceId(), entity.getProductId(), entity.getCategoryId(),
			entity.getHash(), entity.getCreatedAt()
		);
	}

}
