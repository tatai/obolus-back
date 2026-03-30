package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;

import java.util.Optional;

public class UpdateProductFileConfigurationInputBuilder extends Builder<UpdateProductFileConfigurationInput> {

	@Override
	public UpdateProductFileConfigurationInput build(int seed) {
		return new UpdateProductFileConfigurationInput(
			seed,
			seed + 1,
			seed + 2,
			seed + 3,
			String.valueOf((char) ('A' + (seed % 26))),
			Optional.empty()
		);
	}

}
