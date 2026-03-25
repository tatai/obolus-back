package es.tatai.obolus.back.infrastructure.repository;

import es.tatai.obolus.back.domain.model.Transaction;
import es.tatai.obolus.back.infrastructure.entity.TransactionEntity;
import es.tatai.obolus.back.infrastructure.entity.TransactionEntity_;
import es.tatai.tools.database_query.Repository;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;

import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
public class LocalTransactionRepositoryHelper {

	private final Repository<TransactionEntity> transactionRepository;
	private final TransactionMapper transactionMapper;

	public Optional<Transaction> find(UUID id) {
		return this.transactionRepository.fetchOne(
				(CriteriaBuilder builder, CriteriaQuery<TransactionEntity> query) -> {
					Root<TransactionEntity> transaction = query.from(TransactionEntity.class);

					query.where(builder.equal(transaction.get(TransactionEntity_.id), id));
				},
				TransactionEntity.class
			)
			.map(this.transactionMapper::map);
	}

}
