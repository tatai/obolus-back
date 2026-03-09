package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.model.Transaction;
import es.tatai.accounting.back.domain.model.TransactionCreateInput;
import es.tatai.accounting.back.domain.repository.TransactionRepository;
import es.tatai.accounting.back.domain.util.Sha256Hasher;
import es.tatai.accounting.back.infrastructure.entity.TransactionEntity;
import es.tatai.tools.database_query.Repository;
import es.tatai.tools.database_query.exception.QueryInsertException;
import lombok.RequiredArgsConstructor;

import java.time.Clock;
import java.time.LocalDateTime;

@RequiredArgsConstructor
public class LocalTransactionRepository implements TransactionRepository {

	private final Repository<TransactionEntity> transactionRepository;
	private final TransactionMapper transactionMapper;
	private final Sha256Hasher sha256Hasher;
	private final Clock clock;

	@Override
	public Transaction create(TransactionCreateInput input) throws ResourceCreateException {
		TransactionEntity entity;
		try {
			entity = this.transactionRepository.insert(
				new TransactionEntity()
					.setDate(input.date())
					.setText(input.text())
					.setAmount(input.amount())
					.setMerchantId(input.merchantId())
					.setPlaceId(input.placeId().orElse(null))
					.setProductId(input.productId())
					.setCategoryId(input.categoryId())
					.setHash(
						this.sha256Hasher.hash(input.date().toString() + input.text() + input.amount().toPlainString())
					)
					.setCreatedAt(LocalDateTime.now(this.clock))
			);
		} catch(QueryInsertException e) {
			throw new ResourceCreateException(e);
		}

		return this.transactionMapper.map(entity);
	}

}
