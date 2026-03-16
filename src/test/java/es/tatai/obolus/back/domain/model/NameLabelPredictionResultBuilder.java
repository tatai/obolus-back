package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;

public class NameLabelPredictionResultBuilder extends Builder<NameLabelPredictionResult> {

	@Override
	public NameLabelPredictionResult build(int seed) {
		return new NameLabelPredictionResult(
			new NameLabelPredictionBuilder().buildList(seed),
			new PlaceLabelPredictionBuilder().buildList(seed)
		);
	}

}
