package es.tatai.accounting.back.application.response;

import es.tatai.accounting.back.Builder;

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
