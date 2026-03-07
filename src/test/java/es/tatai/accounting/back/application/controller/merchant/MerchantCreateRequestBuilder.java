package es.tatai.accounting.back.application.controller.merchant;

import es.tatai.accounting.back.Builder;

public class MerchantCreateRequestBuilder extends Builder<MerchantCreateRequest> {

	@Override
	public MerchantCreateRequest build(int seed) {
		return new MerchantCreateRequest().setName("::name-" + seed + "::").setLabel("::label-" + seed + "::");
	}

}
