package es.tatai.obolus.back.application.controller.merchant;

import es.tatai.obolus.back.Builder;

public class MerchantCreateRequestBuilder extends Builder<MerchantCreateRequest> {

	@Override
	public MerchantCreateRequest build(int seed) {
		return new MerchantCreateRequest().setName("::name-" + seed + "::");
	}

}
