package es.tatai.obolus.back.infrastructure.repository;

import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceDeleteException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.Transaction;
import es.tatai.obolus.back.domain.model.TransactionCategoryGroup;
import es.tatai.obolus.back.domain.model.TransactionCategoryMonthTotal;
import es.tatai.obolus.back.domain.model.TransactionCreateInput;
import es.tatai.obolus.back.domain.model.TransactionDraft;
import es.tatai.obolus.back.domain.model.TransactionFilter;
import es.tatai.obolus.back.domain.model.TransactionNameGroup;
import es.tatai.obolus.back.domain.model.TransactionUpdateInput;
import es.tatai.obolus.back.domain.repository.TransactionRepository;
import es.tatai.obolus.back.domain.util.Sha256Hasher;
import es.tatai.obolus.back.infrastructure.entity.TransactionEntity;
import es.tatai.obolus.back.infrastructure.entity.TransactionEntity_;
import es.tatai.tools.database_query.Page;
import es.tatai.tools.database_query.Repository;
import es.tatai.tools.database_query.exception.QueryDeleteException;
import es.tatai.tools.database_query.exception.QueryExecuteException;
import es.tatai.tools.database_query.exception.QueryInsertException;
import jakarta.persistence.Tuple;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaDelete;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.CriteriaUpdate;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;
import org.hibernate.query.criteria.HibernateCriteriaBuilder;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
public class LocalTransactionRepository implements TransactionRepository {

	private final Repository<TransactionEntity> transactionRepository;
	private final LocalTransactionRepositoryHelper localTransactionRepositoryHelper;
	private final TransactionMapper transactionMapper;
	private final Sha256Hasher sha256Hasher;
	private final Clock clock;
	private final int maxTrainingNamesRepetitions;
	private final int maxTrainingCategoriesRepetitions;

	@Override
	public List<Transaction> findAll(int page, int pageSize, TransactionFilter filter) {
		return this.transactionRepository.execute(
			(CriteriaBuilder builder, CriteriaQuery<TransactionEntity> query) -> {
				Root<TransactionEntity> transaction = query.from(TransactionEntity.class);

				List<Predicate> predicates = this.addFilterConditions(builder, filter, transaction);
				if(!predicates.isEmpty()) {
					query.where(builder.and(predicates.toArray(new Predicate[0])));
				}
				query.orderBy(
					builder.desc(transaction.get(TransactionEntity_.date)),
					builder.desc(transaction.get(TransactionEntity_.createdAt))
				);
			},
			TransactionEntity.class,
			new Page(page, pageSize)
		).stream().map(this.transactionMapper::map).toList();
	}

	@Override
	public long count(TransactionFilter filter) {
		return this.transactionRepository.count(
			(CriteriaBuilder builder, CriteriaQuery<Long> query) -> {
				Root<TransactionEntity> transaction = query.from(TransactionEntity.class);

				List<Predicate> predicates = this.addFilterConditions(builder, filter, transaction);
				if(!predicates.isEmpty()) {
					query.where(builder.and(predicates.toArray(new Predicate[0])));
				}
				query.select(builder.count(transaction));
			}
		);
	}

	@Override
	public Optional<Transaction> find(UUID id) {
		return this.localTransactionRepositoryHelper.find(id);
	}

	@Override
	public boolean isValid(UUID id) {
		return this.transactionRepository.count(
			(CriteriaBuilder builder, CriteriaQuery<Long> query) -> {
				Root<TransactionEntity> transaction = query.from(TransactionEntity.class);
				query.select(builder.count(transaction))
					.where(builder.equal(transaction.get(TransactionEntity_.id), id));
			}
		) > 0;
	}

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
					.setComment(input.comment().orElse(null))
					.setProductId(input.productId())
					.setCategoryId(input.categoryId())
					.setHash(this.hashFor(input.date(), input.text(), input.amount()))
					.setCreatedAt(LocalDateTime.now(this.clock))
			);
		} catch(QueryInsertException e) {
			throw new ResourceCreateException(e);
		}

		return this.transactionMapper.map(entity);
	}

	@Override
	public Transaction update(
		UUID id,
		TransactionUpdateInput input
	) throws ResourceUpdateException, ResourceNotAvailableException {
		String hash = this.hashFor(input.date(), input.text(), input.amount());
		int affectedRows;
		try {
			affectedRows = this.transactionRepository.update(
				(CriteriaBuilder builder, CriteriaUpdate<TransactionEntity> query) -> {
					Root<TransactionEntity> transaction = query.from(TransactionEntity.class);

					query.set(transaction.get(TransactionEntity_.date), input.date())
						.set(transaction.get(TransactionEntity_.text), input.text())
						.set(transaction.get(TransactionEntity_.amount), input.amount())
						.set(transaction.get(TransactionEntity_.merchantId), input.merchantId())
						.set(transaction.get(TransactionEntity_.placeId), input.placeId().orElse(null))
						.set(transaction.get(TransactionEntity_.productId), input.productId())
						.set(transaction.get(TransactionEntity_.categoryId), input.categoryId())
						.set(transaction.get(TransactionEntity_.comment), input.comment().orElse(null))
						.set(transaction.get(TransactionEntity_.hash), hash)
						.where(builder.equal(transaction.get(TransactionEntity_.id), id));
				},
				TransactionEntity.class
			);
		} catch(QueryExecuteException e) {
			throw new ResourceUpdateException(e);
		}

		if(affectedRows == 0) {
			throw new ResourceNotAvailableException("Cannot update any transaction with id " + id);
		}

		return this.localTransactionRepositoryHelper.find(id)
			.orElseThrow(() -> new ResourceNotAvailableException("Cannot load transaction with id " + id));
	}

	@Override
	public void delete(UUID id) throws ResourceDeleteException, ResourceNotAvailableException {
		int affectedRows;
		try {
			affectedRows = this.transactionRepository.delete(
				(CriteriaBuilder builder, CriteriaDelete<TransactionEntity> query) -> {
					Root<TransactionEntity> transaction = query.from(TransactionEntity.class);
					query.where(builder.equal(transaction.get(TransactionEntity_.id), id));
				},
				TransactionEntity.class
			);
		} catch(QueryDeleteException e) {
			throw new ResourceDeleteException(e);
		}

		if(affectedRows == 0) {
			throw new ResourceNotAvailableException("Cannot delete transaction with id " + id);
		}
	}

	@Override
	public boolean exist(TransactionDraft draft) {
		return draft.date().flatMap((LocalDate date) ->
			draft.text().flatMap((String text) ->
				draft.amount().map((BigDecimal amount) ->
					this.hashFor(date, text, amount)
				)
			)
		).map((String hash) ->
			this.transactionRepository.count(
				(CriteriaBuilder builder, CriteriaQuery<Long> query) -> {
					Root<TransactionEntity> transaction = query.from(TransactionEntity.class);
					query.select(builder.count(transaction))
						.where(builder.equal(transaction.get(TransactionEntity_.hash), hash));
				}
			) > 0
		).orElse(false);
	}

	private String hashFor(LocalDate date, String text, BigDecimal amount) {
		return this.sha256Hasher.hash(date.toString() + text + amount.setScale(4, RoundingMode.HALF_UP)
			.toPlainString());
	}

	@Override
	public List<TransactionNameGroup> findTrainingNames() {
		return this.transactionRepository.execute(
			(CriteriaBuilder builder, CriteriaQuery<Tuple> query) -> {
				Root<TransactionEntity> transaction = query.from(TransactionEntity.class);
				query.multiselect(
					transaction.get(TransactionEntity_.text),
					transaction.get(TransactionEntity_.merchantId),
					transaction.get(TransactionEntity_.placeId),
					builder.count(transaction)
				).groupBy(
					transaction.get(TransactionEntity_.text),
					transaction.get(TransactionEntity_.merchantId),
					transaction.get(TransactionEntity_.placeId)
				);
			}
		).stream().flatMap((Tuple tuple) -> {
			TransactionNameGroup group = new TransactionNameGroup(
				tuple.get(0, String.class),
				tuple.get(1, UUID.class),
				Optional.ofNullable(tuple.get(2, UUID.class))
			);
			int copies = (int)Math.min(tuple.get(3, Long.class), this.maxTrainingNamesRepetitions);
			return Collections.nCopies(copies, group).stream();
		}).toList();
	}

	@Override
	public List<TransactionCategoryGroup> findTrainingCategories() {
		return this.transactionRepository.execute(
			(CriteriaBuilder builder, CriteriaQuery<Tuple> query) -> {
				Root<TransactionEntity> transaction = query.from(TransactionEntity.class);
				query.multiselect(
					transaction.get(TransactionEntity_.merchantId),
					transaction.get(TransactionEntity_.categoryId),
					builder.count(transaction)
				).groupBy(
					transaction.get(TransactionEntity_.merchantId),
					transaction.get(TransactionEntity_.categoryId)
				);
			}
		).stream().flatMap((Tuple tuple) -> {
			TransactionCategoryGroup group = new TransactionCategoryGroup(
				tuple.get(0, UUID.class),
				tuple.get(1, UUID.class)
			);
			int copies = (int)Math.min(tuple.get(2, Long.class), this.maxTrainingCategoriesRepetitions);
			return Collections.nCopies(copies, group).stream();
		}).toList();
	}

	@Override
	public List<TransactionCategoryMonthTotal> aggregateCategoryTotalsByMonth(LocalDate fromDate, LocalDate toDate) {
		return this.transactionRepository.execute(
			(CriteriaBuilder builder, CriteriaQuery<Tuple> query) -> {
				HibernateCriteriaBuilder hibernateBuilder = (HibernateCriteriaBuilder)builder;
				Root<TransactionEntity> transaction = query.from(TransactionEntity.class);
				Expression<Integer> year = hibernateBuilder.year(transaction.get(TransactionEntity_.date));
				Expression<Integer> month = hibernateBuilder.month(transaction.get(TransactionEntity_.date));

				query.multiselect(
					transaction.get(TransactionEntity_.categoryId),
					year,
					month,
					builder.sum(transaction.get(TransactionEntity_.amount))
				).where(
					builder.and(
						builder.greaterThanOrEqualTo(transaction.get(TransactionEntity_.date), fromDate),
						builder.lessThan(transaction.get(TransactionEntity_.date), toDate)
					)
				).groupBy(
					transaction.get(TransactionEntity_.categoryId),
					year,
					month
				).orderBy(
					builder.asc(year),
					builder.asc(month),
					builder.asc(transaction.get(TransactionEntity_.categoryId))
				);
			}
		).stream().map((Tuple tuple) -> new TransactionCategoryMonthTotal(
			tuple.get(0, UUID.class),
			tuple.get(1, Integer.class),
			tuple.get(2, Integer.class),
			tuple.get(3, BigDecimal.class)
		)).toList();
	}

	private List<Predicate> addFilterConditions(
		CriteriaBuilder builder,
		TransactionFilter filter,
		Root<TransactionEntity> transaction
	) {
		List<Predicate> predicates = new ArrayList<>();

		filter.fromDate().ifPresent((LocalDate from) ->
			predicates.add(builder.greaterThanOrEqualTo(transaction.get(TransactionEntity_.date), from)));
		filter.toDate().ifPresent((LocalDate to) ->
			predicates.add(builder.lessThan(transaction.get(TransactionEntity_.date), to)));
		filter.description().ifPresent((String desc) ->
			predicates.add(builder.like(
				builder.lower(transaction.get(TransactionEntity_.text)),
				"%" + desc.toLowerCase() + "%"
			)));
		filter.minAmount().ifPresent((BigDecimal min) ->
			predicates.add(builder.greaterThanOrEqualTo(transaction.get(TransactionEntity_.amount), min)));
		filter.maxAmount().ifPresent((BigDecimal max) ->
			predicates.add(builder.lessThanOrEqualTo(transaction.get(TransactionEntity_.amount), max)));
		filter.merchantIds().ifPresent((List<UUID> ids) ->
			predicates.add(transaction.get(TransactionEntity_.merchantId).in(ids)));
		filter.placeIds().ifPresent((List<UUID> ids) ->
			predicates.add(transaction.get(TransactionEntity_.placeId).in(ids)));
		filter.categoryIds().ifPresent((List<UUID> ids) ->
			predicates.add(transaction.get(TransactionEntity_.categoryId).in(ids)));
		filter.productIds().ifPresent((List<UUID> ids) ->
			predicates.add(transaction.get(TransactionEntity_.productId).in(ids)));
		filter.comment().ifPresent((String comm) ->
			predicates.add(builder.like(
				builder.lower(transaction.get(TransactionEntity_.comment)),
				"%" + comm.toLowerCase() + "%"
			)));

		return predicates;
	}

}
