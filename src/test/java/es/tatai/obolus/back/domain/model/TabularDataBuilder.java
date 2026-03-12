package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;

import java.util.stream.IntStream;

public class TabularDataBuilder extends Builder<TabularData> {

	@Override
	public TabularData build(int seed) {
		TabularData.Builder builder = new TabularData.Builder();

		IntStream.range(1, seed + 1).boxed().forEach((Integer i) -> builder.addRow(new TabularRowBuilder().build(i)));

		return builder.build();
	}

}
