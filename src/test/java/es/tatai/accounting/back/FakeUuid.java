package es.tatai.accounting.back;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.IntStream;

public class FakeUuid {

	private static final Map<Integer, UUID> seeds = new HashMap<>();
	private static final String SEED_FORMAT = "%08d".concat(UUID.randomUUID()
		.toString()
		.substring(8, 24)
		.concat("%012d"));

	public static UUID uuid(int seed) {
		seeds.putIfAbsent(seed, UUID.fromString(String.format(SEED_FORMAT, seed, seed)));
		return seeds.get(seed);
	}

	public static List<UUID> list(int items) {
		return IntStream.range(0, items).boxed().map(FakeUuid::uuid).toList();
	}

}