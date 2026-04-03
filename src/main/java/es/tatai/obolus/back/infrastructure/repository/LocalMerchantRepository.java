package es.tatai.obolus.back.infrastructure.repository;

import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.Merchant;
import es.tatai.obolus.back.domain.model.MerchantFilter;
import es.tatai.obolus.back.domain.repository.MerchantRepository;
import es.tatai.obolus.back.domain.service.LabelGenerator;
import es.tatai.obolus.back.infrastructure.entity.MerchantEntity;
import es.tatai.obolus.back.infrastructure.entity.MerchantEntity_;
import es.tatai.tools.database_query.Page;
import es.tatai.tools.database_query.Repository;
import es.tatai.tools.database_query.exception.QueryExecuteException;
import es.tatai.tools.database_query.exception.QueryInsertException;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.CriteriaUpdate;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
public class LocalMerchantRepository implements MerchantRepository {

	private final Repository<MerchantEntity> merchantRepository;
	private final LocalMerchantRepositoryHelper localMerchantRepositoryHelper;
	private final MerchantMapper merchantMapper;
	private final LabelGenerator labelGenerator;
	private final Clock clock;

	@Override
	public List<Merchant> findAll() {
		return this.merchantRepository.execute(
			(CriteriaBuilder builder, CriteriaQuery<MerchantEntity> query) -> {
				Root<MerchantEntity> merchant = query.from(MerchantEntity.class);

				query.orderBy(builder.asc(merchant.get(MerchantEntity_.name)));
			},
			MerchantEntity.class
		).stream().map(this.merchantMapper::map).toList();
	}

	@Override
	public List<Merchant> findAll(int page, int pageSize, MerchantFilter filter) {
		return this.merchantRepository.execute(
			(CriteriaBuilder builder, CriteriaQuery<MerchantEntity> query) -> {
				Root<MerchantEntity> merchant = query.from(MerchantEntity.class);
				List<Predicate> predicates = this.buildFilterPredicates(builder, filter, merchant);

				if(!predicates.isEmpty()) {
					query.where(builder.and(predicates.toArray(new Predicate[0])));
				}

				query.orderBy(builder.asc(merchant.get(MerchantEntity_.name)));
			},
			MerchantEntity.class,
			new Page(page, pageSize)
		).stream().map(this.merchantMapper::map).toList();
	}

	@Override
	public long count(MerchantFilter filter) {
		return this.merchantRepository.count(
			(CriteriaBuilder builder, CriteriaQuery<Long> query) -> {
				Root<MerchantEntity> merchant = query.from(MerchantEntity.class);
				List<Predicate> predicates = this.buildFilterPredicates(builder, filter, merchant);

				query.select(builder.count(merchant));

				if(!predicates.isEmpty()) {
					query.where(builder.and(predicates.toArray(new Predicate[0])));
				}
			}
		);
	}

	private List<Predicate> buildFilterPredicates(
		CriteriaBuilder builder,
		MerchantFilter filter,
		Root<MerchantEntity> merchant
	) {
		List<Predicate> predicates = new ArrayList<>();

		filter.name().ifPresent((String name) -> predicates.add(
			builder.like(builder.lower(merchant.get(MerchantEntity_.name)), "%" + name.toLowerCase() + "%")
		));

		return predicates;
	}

	@Override
	public Optional<Merchant> find(UUID id) {
		return this.localMerchantRepositoryHelper.find(id);
	}

	@Override
	public Optional<Merchant> findByLabel(String label) {
		return this.merchantRepository.fetchOne(
				(CriteriaBuilder builder, CriteriaQuery<MerchantEntity> query) -> {
					Root<MerchantEntity> merchant = query.from(MerchantEntity.class);

					query.where(builder.equal(merchant.get(MerchantEntity_.label), label));
				},
				MerchantEntity.class
			)
			.map(this.merchantMapper::map);
	}

	@Override
	public Merchant create(String name) throws ResourceCreateException {
		MerchantEntity merchant;
		try {
			merchant = this.merchantRepository.insert(
				new MerchantEntity().setName(name)
					.setLabel(this.labelGenerator.generate(name))
					.setCreatedAt(LocalDateTime.now(this.clock))
			);
		} catch(QueryInsertException e) {
			throw new ResourceCreateException(e);
		}

		return this.merchantMapper.map(merchant);
	}

	@Override
	public Merchant update(
		UUID id,
		String name
	) throws ResourceUpdateException, ResourceNotAvailableException {
		String label = this.labelGenerator.generate(name);
		int affectedRows;
		try {
			affectedRows = this.merchantRepository.update(
				(CriteriaBuilder builder, CriteriaUpdate<MerchantEntity> query) -> {
					Root<MerchantEntity> merchant = query.from(MerchantEntity.class);

					query.set(merchant.get(MerchantEntity_.name), name)
						.set(merchant.get(MerchantEntity_.label), label)
						.where(builder.equal(merchant.get(MerchantEntity_.id), id));
				},
				MerchantEntity.class
			);
		} catch(QueryExecuteException e) {
			throw new ResourceUpdateException(e);
		}

		if(affectedRows == 0) {
			throw new ResourceNotAvailableException("Cannot update any merchant with id " + id);
		}

		return this.localMerchantRepositoryHelper.find(id)
			.orElseThrow(() -> new ResourceNotAvailableException("Cannot load merchant with id " + id));
	}

	@Override
	public boolean isValid(UUID id) {
		return this.merchantRepository.count(
			(CriteriaBuilder builder, CriteriaQuery<Long> query) -> {
				Root<MerchantEntity> merchant = query.from(MerchantEntity.class);

				query.select(builder.count(merchant)).where(builder.equal(merchant.get(MerchantEntity_.id), id));
			}
		) > 0;
	}

}
