package es.tatai.accounting.back.application.controller.merchant;

import es.tatai.accounting.back.domain.model.Merchant;

public class MerchantResponseMapper {

	public MerchantResponse map(Merchant merchant) {
		return new MerchantResponse(merchant.id(), merchant.name(), merchant.label(), merchant.createdAt());
	}

}
