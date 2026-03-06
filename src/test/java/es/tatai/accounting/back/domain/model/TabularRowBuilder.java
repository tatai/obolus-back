package es.tatai.accounting.back.domain.model;

import es.tatai.accounting.back.Builder;

import java.util.stream.IntStream;

public class TabularRowBuilder extends Builder<TabularRow> {

	@Override
	public TabularRow build(int seed) {
		return new TabularRow(
			seed,
			IntStream.range(1, seed + 1).boxed().map((Integer i) -> "::cell-" + i + "::").toList()
		);
	}

}
