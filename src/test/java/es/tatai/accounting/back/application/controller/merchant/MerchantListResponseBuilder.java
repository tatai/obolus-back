package es.tatai.accounting.back.application.controller.merchant;

import es.tatai.accounting.back.Builder;

public class MerchantListResponseBuilder extends Builder<MerchantListResponse> {

	@Override
	public MerchantListResponse build(int seed) {
		return new MerchantListResponse(
			new MerchantResponseBuilder().buildList(seed)
		);
	}

}
