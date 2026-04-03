package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;

import java.util.Optional;

public class MerchantFilterBuilder extends Builder<MerchantFilter> {

	@Override
	public MerchantFilter build(int seed) {
		return new MerchantFilter(Optional.of("::name-" + seed + "::"));
	}

}
