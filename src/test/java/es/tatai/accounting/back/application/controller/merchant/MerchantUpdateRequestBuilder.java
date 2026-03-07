package es.tatai.accounting.back.application.controller.merchant;

import es.tatai.accounting.back.Builder;

public class MerchantUpdateRequestBuilder extends Builder<MerchantUpdateRequest> {

	@Override
	public MerchantUpdateRequest build(int seed) {
		return new MerchantUpdateRequest().setName("::name-" + seed + "::").setLabel("::label-" + seed + "::");
	}

}
