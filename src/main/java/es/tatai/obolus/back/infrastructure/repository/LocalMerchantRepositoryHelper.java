package es.tatai.obolus.back.infrastructure.repository;

import es.tatai.obolus.back.domain.model.Merchant;
import es.tatai.obolus.back.infrastructure.entity.MerchantEntity;
import es.tatai.obolus.back.infrastructure.entity.MerchantEntity_;
import es.tatai.tools.database_query.Repository;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;

import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
public class LocalMerchantRepositoryHelper {

	private final Repository<MerchantEntity> merchantRepository;
	private final MerchantMapper merchantMapper;

	public Optional<Merchant> find(UUID id) {
		return this.merchantRepository.fetchOne(
				(CriteriaBuilder builder, CriteriaQuery<MerchantEntity> query) -> {
					Root<MerchantEntity> merchant = query.from(MerchantEntity.class);

					query.where(builder.equal(merchant.get(MerchantEntity_.id), id));
				},
				MerchantEntity.class
			)
			.map(this.merchantMapper::map);
	}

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

}
