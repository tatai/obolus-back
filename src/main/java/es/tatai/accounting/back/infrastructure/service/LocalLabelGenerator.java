package es.tatai.accounting.back.infrastructure.service;

import es.tatai.accounting.back.domain.service.LabelGenerator;

import java.text.Normalizer;
import java.util.Map;
import java.util.regex.Pattern;

public class LocalLabelGenerator implements LabelGenerator {

	private static final Pattern DIACRITICS_PATTERN = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
	private static final Pattern NON_ALPHANUMERIC_PATTERN = Pattern.compile("[^a-z0-9_]");
	private static final Pattern MULTIPLE_UNDERSCORES_PATTERN = Pattern.compile("_+");

	private static final Map<String, String> SPECIAL_CHARACTERS = Map.of(
		"ñ", "n",
		"Ñ", "n",
		"ß", "ss",
		"æ", "ae",
		"Æ", "ae",
		"ø", "o",
		"Ø", "o",
		"œ", "oe",
		"Œ", "oe"
	);

	@Override
	public String generate(String name) {
		if (name == null || name.isBlank()) {
			return "";
		}

		String result = name;

		for (Map.Entry<String, String> entry : SPECIAL_CHARACTERS.entrySet()) {
			result = result.replace(entry.getKey(), entry.getValue());
		}

		result = Normalizer.normalize(result, Normalizer.Form.NFD);

		result = DIACRITICS_PATTERN.matcher(result).replaceAll("");

		result = result.toLowerCase();

		result = result.replace(" ", "_");

		result = NON_ALPHANUMERIC_PATTERN.matcher(result).replaceAll("");

		result = MULTIPLE_UNDERSCORES_PATTERN.matcher(result).replaceAll("_");

		result = result.replaceAll("^_|_$", "");

		return result;
	}

}

