package es.tatai.accounting.back.infrastructure.vendor.okhttp;

import lombok.RequiredArgsConstructor;

import java.util.Random;

@RequiredArgsConstructor
public class CorrelationTokenGenerator {

	private static final int LENGTH = 16;
	private static final char[] SYMBOLS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".toCharArray();

	private final Random random;

	public String generate() {
		return this.random.ints(LENGTH, SYMBOLS.length)
			.limit(LENGTH)
			.mapToObj(this::mapToString)
			.reduce("", (a, b) -> a + b);
	}

	private String mapToString(int index) {
		return String.valueOf(SYMBOLS[index]);
	}

}
