package es.tatai.obolus.back.application.controller.merchant;

import es.tatai.obolus.back.domain.model.Merchant;

public class MerchantResponseMapper {

	public MerchantResponse map(Merchant merchant) {
		return new MerchantResponse(merchant.id(), merchant.name(), merchant.createdAt());
	}

}
