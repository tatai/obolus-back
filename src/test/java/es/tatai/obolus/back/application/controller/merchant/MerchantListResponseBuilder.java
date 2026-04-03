package es.tatai.obolus.back.application.controller.merchant;

import es.tatai.obolus.back.Builder;

public class MerchantListResponseBuilder extends Builder<MerchantListResponse> {

	@Override
	public MerchantListResponse build(int seed) {
		return new MerchantListResponse(
			new MerchantResponseBuilder().buildList(seed),
			seed,
			seed + 100,
			(long) seed + 200
		);
	}

}
