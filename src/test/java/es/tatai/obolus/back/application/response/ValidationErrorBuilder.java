package es.tatai.obolus.back.application.response;

import es.tatai.obolus.back.Builder;

import java.util.stream.IntStream;

public class ValidationErrorBuilder extends Builder<ValidationError> {

	@Override
	public ValidationError build(int seed) {
		return new ValidationError(
			"::key-" + seed + "::",
			IntStream.range(0, seed + 1).boxed().map((Integer i) -> "::code-" + seed + "::").toList()
		);
	}

}
