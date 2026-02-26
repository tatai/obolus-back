package es.tatai.accounting.back;

import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class FakeClock {

	private static final Map<Integer, LocalDateTime> dateTimeSeeds = new HashMap<>();
	private static final Map<Integer, LocalDate> dateSeeds = new HashMap<>();

	public static LocalDateTime dateTime(int seed) {
		if(!dateTimeSeeds.containsKey(seed)) {
			dateTimeSeeds.put(
				seed,
				LocalDateTime.now()
					.minusSeconds(new SecureRandom().nextInt(86400) + 10)
					.plusSeconds(new SecureRandom().nextInt(86400) + 10)
			);
		}

		return dateTimeSeeds.get(seed);
	}

	public static LocalDate date(int seed) {
		if(!dateSeeds.containsKey(seed)) {
			dateSeeds.put(
				seed,
				LocalDate.now().minusDays(new Random().nextInt(365) + 1).plusDays(new Random().nextInt(365) + 1)
			);
		}

		return dateSeeds.get(seed);
	}

}
