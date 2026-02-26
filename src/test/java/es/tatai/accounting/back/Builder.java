package es.tatai.accounting.back;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public abstract class Builder<T> {

	public abstract T build(int seed);

	public List<T> buildList(int items) {
		return Arrays.stream(IntStream.range(0, items).toArray()).mapToObj(this::build).toList();
	}
}
