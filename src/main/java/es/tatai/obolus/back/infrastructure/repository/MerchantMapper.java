package es.tatai.obolus.back.infrastructure.repository;

import es.tatai.obolus.back.domain.model.Merchant;
import es.tatai.obolus.back.infrastructure.entity.MerchantEntity;

public class MerchantMapper {

	public Merchant map(MerchantEntity entity) {
		return new Merchant(entity.getId(), entity.getName(), entity.getLabel(), entity.getCreatedAt());
	}

}
