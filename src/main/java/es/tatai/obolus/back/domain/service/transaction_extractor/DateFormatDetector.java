package es.tatai.obolus.back.domain.service.transaction_extractor;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DateFormatDetector {

	private static final Pattern SLASH_DATE_PATTERN = Pattern.compile("^(\\d{1,2})/(\\d{1,2})/\\d{2,4}$");

	public DateExtractor detect(List<String> dateStrings) {
		boolean hasFirstSegmentAboveTwelve = false;
		boolean hasSecondSegmentAboveTwelve = false;

		for(String dateString : dateStrings) {
			Matcher matcher = SLASH_DATE_PATTERN.matcher(dateString.trim());
			if(!matcher.matches()) {
				continue;
			}
			int firstSegment = Integer.parseInt(matcher.group(1));
			int secondSegment = Integer.parseInt(matcher.group(2));
			if(firstSegment > 12) {
				hasFirstSegmentAboveTwelve = true;
			}
			if(secondSegment > 12) {
				hasSecondSegmentAboveTwelve = true;
			}
		}

		if(hasFirstSegmentAboveTwelve) {
			return DateExtractor.european();
		}
		if(hasSecondSegmentAboveTwelve) {
			return DateExtractor.american();
		}
		return DateExtractor.autoDetect();
	}

}
