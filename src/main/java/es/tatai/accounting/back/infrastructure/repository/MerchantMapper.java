package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.domain.model.Merchant;
import es.tatai.accounting.back.infrastructure.entity.MerchantEntity;

public class MerchantMapper {

	public Merchant map(MerchantEntity entity) {
		return new Merchant(entity.getId(), entity.getName(), entity.getLabel(), entity.getCreatedAt());
	}

}
