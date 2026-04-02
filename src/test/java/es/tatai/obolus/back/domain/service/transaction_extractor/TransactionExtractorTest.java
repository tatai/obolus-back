package es.tatai.obolus.back.domain.service.transaction_extractor;

import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.domain.model.ProjectFileConfiguration;
import es.tatai.obolus.back.domain.model.TabularData;
import es.tatai.obolus.back.domain.model.TabularRowBuilder;
import es.tatai.obolus.back.domain.model.TransactionDraft;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransactionExtractorTest {

	@InjectMocks
	private TransactionExtractor extractor;

	@Mock
	private TabularData tabularData;

	@Mock
	private TextExtractor textExtractor;

	@Mock
	private DateFormatDetector dateFormatDetector;

	@Mock
	private AmountExtractor amountExtractor;

	@Mock
	private ProjectFileConfiguration projectFileConfiguration;

	@Test
	void given_data_then_load_rows_from_starting_point() {
		when(this.tabularData.rows(anyInt())).thenReturn(new TabularRowBuilder().buildList(5));
		when(this.projectFileConfiguration.startRow()).thenReturn(3);
		when(this.projectFileConfiguration.feeColumn()).thenReturn(Optional.empty());
		when(this.dateFormatDetector.detect(any())).thenReturn(DateExtractor.autoDetect());

		this.extractor.extract(this.tabularData);

		verify(this.tabularData).rows(3);
	}

	@Test
	void given_rows_then_extract_values_of_all_columns() {
		when(this.tabularData.rows(anyInt()))
			.thenReturn(Arrays.asList(
				new TabularRowBuilder().build(4),
				new TabularRowBuilder().build(8)
			));
		when(this.projectFileConfiguration.amountColumn()).thenReturn(3);
		when(this.projectFileConfiguration.textColumn()).thenReturn(2);
		when(this.projectFileConfiguration.dateColumn()).thenReturn(1);
		when(this.projectFileConfiguration.feeColumn()).thenReturn(Optional.empty());
		when(this.dateFormatDetector.detect(any())).thenReturn(DateExtractor.autoDetect());

		this.extractor.extract(this.tabularData);

		verify(this.textExtractor).extract(new TabularRowBuilder().build(4), 3);
		verify(this.textExtractor).extract(new TabularRowBuilder().build(4), 2);
		verify(this.textExtractor, times(2)).extract(new TabularRowBuilder().build(4), 1);
		verify(this.textExtractor).extract(new TabularRowBuilder().build(8), 3);
		verify(this.textExtractor).extract(new TabularRowBuilder().build(8), 2);
		verify(this.textExtractor, times(2)).extract(new TabularRowBuilder().build(8), 1);
	}

	@Test
	void given_date_strings_then_request_date_format_detection() {
		when(this.tabularData.rows(anyInt())).thenReturn(new TabularRowBuilder().buildList(3));
		when(this.projectFileConfiguration.dateColumn()).thenReturn(5);
		when(this.projectFileConfiguration.feeColumn()).thenReturn(Optional.empty());
		when(this.textExtractor.extract(any(), anyInt())).thenReturn(Optional.empty());
		when(this.textExtractor.extract(any(), eq(5))).thenReturn(Optional.of("::date-string::"));
		when(this.dateFormatDetector.detect(any())).thenReturn(DateExtractor.autoDetect());

		this.extractor.extract(this.tabularData);

		verify(this.dateFormatDetector).detect(List.of("::date-string::", "::date-string::", "::date-string::"));
	}

	@Test
	void given_rows_when_string_value_of_date_is_available_then_convert_to_date() {
		when(this.tabularData.rows(anyInt())).thenReturn(new TabularRowBuilder().buildList(2));
		when(this.projectFileConfiguration.dateColumn()).thenReturn(1);
		when(this.projectFileConfiguration.feeColumn()).thenReturn(Optional.empty());
		when(this.textExtractor.extract(any(), anyInt())).thenReturn(Optional.empty());
		when(this.textExtractor.extract(any(), eq(1)))
			.thenReturn(Optional.of("::date-1::"))
			.thenReturn(Optional.of("::date-2::"))
			.thenReturn(Optional.of("::date-1::"))
			.thenReturn(Optional.of("::date-2::"));
		DateExtractor mockDateExtractor = mock(DateExtractor.class);
		when(this.dateFormatDetector.detect(any())).thenReturn(mockDateExtractor);

		this.extractor.extract(this.tabularData);

		verify(mockDateExtractor).extract("::date-1::");
		verify(mockDateExtractor).extract("::date-2::");
	}

	@Test
	void given_rows_when_string_value_of_amount_is_available_then_convert_to_number() {
		when(this.tabularData.rows(anyInt())).thenReturn(new TabularRowBuilder().buildList(1));
		when(this.projectFileConfiguration.amountColumn()).thenReturn(3);
		when(this.projectFileConfiguration.feeColumn()).thenReturn(Optional.empty());
		when(this.textExtractor.extract(any(), anyInt())).thenReturn(Optional.empty());
		when(this.textExtractor.extract(any(), eq(3))).thenReturn(Optional.of("::amount::"));
		when(this.dateFormatDetector.detect(any())).thenReturn(DateExtractor.autoDetect());

		this.extractor.extract(this.tabularData);

		verify(this.amountExtractor).extract("::amount::");
	}

	@Test
	void given_rows_when_values_are_available_then_return_transaction_draft() {
		when(this.tabularData.rows(anyInt())).thenReturn(new TabularRowBuilder().buildList(2));
		when(this.projectFileConfiguration.dateColumn()).thenReturn(1);
		when(this.projectFileConfiguration.textColumn()).thenReturn(2);
		when(this.projectFileConfiguration.amountColumn()).thenReturn(3);
		when(this.projectFileConfiguration.feeColumn()).thenReturn(Optional.empty());
		when(this.textExtractor.extract(any(), eq(1)))
			.thenReturn(Optional.of("::date-1::"))
			.thenReturn(Optional.of("::date-2::"))
			.thenReturn(Optional.of("::date-1::"))
			.thenReturn(Optional.of("::date-2::"));
		when(this.textExtractor.extract(any(), eq(2)))
			.thenReturn(Optional.of("::text-1::"))
			.thenReturn(Optional.of("::text-2::"));
		when(this.textExtractor.extract(any(), eq(3)))
			.thenReturn(Optional.of("::amount-1::"))
			.thenReturn(Optional.of("::amount-2::"));
		DateExtractor mockDateExtractor = mock(DateExtractor.class);
		when(this.dateFormatDetector.detect(any())).thenReturn(mockDateExtractor);
		when(mockDateExtractor.extract(any()))
			.thenReturn(Optional.of(FakeClock.date(3)))
			.thenReturn(Optional.of(FakeClock.date(9)));
		when(this.amountExtractor.extract(any()))
			.thenReturn(Optional.of(BigDecimal.valueOf(4.50)))
			.thenReturn(Optional.of(BigDecimal.valueOf(11.30)));

		List<TransactionDraft> transactionDrafts = this.extractor.extract(this.tabularData);

		assertEquals(
			Arrays.asList(
				new TransactionDraft(
					Optional.of(FakeClock.date(3)),
					Optional.of("::text-1::"),
					Optional.of(BigDecimal.valueOf(4.50))
				),
				new TransactionDraft(
					Optional.of(FakeClock.date(9)),
					Optional.of("::text-2::"),
					Optional.of(BigDecimal.valueOf(11.30))
				)
			),
			transactionDrafts
		);
	}

	@Test
	void given_feeColumn_when_both_amounts_are_nonzero_then_produce_two_drafts() {
		when(this.tabularData.rows(anyInt())).thenReturn(new TabularRowBuilder().buildList(1));
		when(this.projectFileConfiguration.dateColumn()).thenReturn(1);
		when(this.projectFileConfiguration.textColumn()).thenReturn(2);
		when(this.projectFileConfiguration.amountColumn()).thenReturn(3);
		when(this.projectFileConfiguration.feeColumn()).thenReturn(Optional.of(4));
		when(this.textExtractor.extract(any(), eq(1)))
			.thenReturn(Optional.of("::date::"))
			.thenReturn(Optional.of("::date::"));
		when(this.textExtractor.extract(any(), eq(2))).thenReturn(Optional.of("::text::"));
		when(this.textExtractor.extract(any(), eq(3))).thenReturn(Optional.of("::amount::"));
		when(this.textExtractor.extract(any(), eq(4))).thenReturn(Optional.of("::fee::"));
		DateExtractor mockDateExtractor = mock(DateExtractor.class);
		when(this.dateFormatDetector.detect(any())).thenReturn(mockDateExtractor);
		when(mockDateExtractor.extract(any())).thenReturn(Optional.of(FakeClock.date(5)));
		when(this.amountExtractor.extract("::amount::")).thenReturn(Optional.of(new BigDecimal("3.23")));
		when(this.amountExtractor.extract("::fee::")).thenReturn(Optional.of(new BigDecimal("0.03")));

		List<TransactionDraft> transactionDrafts = this.extractor.extract(this.tabularData);

		assertEquals(
			Arrays.asList(
				new TransactionDraft(
					Optional.of(FakeClock.date(5)),
					Optional.of("::text::"),
					Optional.of(new BigDecimal("3.23"))
				),
				new TransactionDraft(
					Optional.of(FakeClock.date(5)),
					Optional.of("::text::"),
					Optional.of(new BigDecimal("-0.03"))
				)
			),
			transactionDrafts
		);
	}

	@Test
	void given_feeColumn_when_fee_is_zero_then_produce_only_main_draft() {
		when(this.tabularData.rows(anyInt())).thenReturn(new TabularRowBuilder().buildList(1));
		when(this.projectFileConfiguration.dateColumn()).thenReturn(1);
		when(this.projectFileConfiguration.textColumn()).thenReturn(2);
		when(this.projectFileConfiguration.amountColumn()).thenReturn(3);
		when(this.projectFileConfiguration.feeColumn()).thenReturn(Optional.of(4));
		when(this.textExtractor.extract(any(), eq(1)))
			.thenReturn(Optional.of("::date::"))
			.thenReturn(Optional.of("::date::"));
		when(this.textExtractor.extract(any(), eq(2))).thenReturn(Optional.of("::text::"));
		when(this.textExtractor.extract(any(), eq(3))).thenReturn(Optional.of("::amount::"));
		when(this.textExtractor.extract(any(), eq(4))).thenReturn(Optional.of("::fee::"));
		DateExtractor mockDateExtractor = mock(DateExtractor.class);
		when(this.dateFormatDetector.detect(any())).thenReturn(mockDateExtractor);
		when(mockDateExtractor.extract(any())).thenReturn(Optional.of(FakeClock.date(7)));
		when(this.amountExtractor.extract("::amount::")).thenReturn(Optional.of(new BigDecimal("2.74")));
		when(this.amountExtractor.extract("::fee::")).thenReturn(Optional.of(new BigDecimal("0.00")));

		List<TransactionDraft> transactionDrafts = this.extractor.extract(this.tabularData);

		assertEquals(
			List.of(new TransactionDraft(
				Optional.of(FakeClock.date(7)),
				Optional.of("::text::"),
				Optional.of(new BigDecimal("2.74"))
			)),
			transactionDrafts
		);
	}

	@Test
	void given_feeColumn_when_main_amount_is_zero_then_produce_only_fee_draft() {
		when(this.tabularData.rows(anyInt())).thenReturn(new TabularRowBuilder().buildList(1));
		when(this.projectFileConfiguration.dateColumn()).thenReturn(1);
		when(this.projectFileConfiguration.textColumn()).thenReturn(2);
		when(this.projectFileConfiguration.amountColumn()).thenReturn(3);
		when(this.projectFileConfiguration.feeColumn()).thenReturn(Optional.of(4));
		when(this.textExtractor.extract(any(), eq(1)))
			.thenReturn(Optional.of("::date::"))
			.thenReturn(Optional.of("::date::"));
		when(this.textExtractor.extract(any(), eq(2))).thenReturn(Optional.of("::text::"));
		when(this.textExtractor.extract(any(), eq(3))).thenReturn(Optional.of("::amount::"));
		when(this.textExtractor.extract(any(), eq(4))).thenReturn(Optional.of("::fee::"));
		DateExtractor mockDateExtractor = mock(DateExtractor.class);
		when(this.dateFormatDetector.detect(any())).thenReturn(mockDateExtractor);
		when(mockDateExtractor.extract(any())).thenReturn(Optional.of(FakeClock.date(2)));
		when(this.amountExtractor.extract("::amount::")).thenReturn(Optional.of(new BigDecimal("0.00")));
		when(this.amountExtractor.extract("::fee::")).thenReturn(Optional.of(new BigDecimal("3.75")));

		List<TransactionDraft> transactionDrafts = this.extractor.extract(this.tabularData);

		assertEquals(
			List.of(new TransactionDraft(
				Optional.of(FakeClock.date(2)),
				Optional.of("::text::"),
				Optional.of(new BigDecimal("-3.75"))
			)),
			transactionDrafts
		);
	}

	@Test
	void given_feeColumn_when_both_amounts_are_zero_then_produce_no_drafts() {
		when(this.tabularData.rows(anyInt())).thenReturn(new TabularRowBuilder().buildList(1));
		when(this.projectFileConfiguration.dateColumn()).thenReturn(1);
		when(this.projectFileConfiguration.textColumn()).thenReturn(2);
		when(this.projectFileConfiguration.amountColumn()).thenReturn(3);
		when(this.projectFileConfiguration.feeColumn()).thenReturn(Optional.of(4));
		when(this.textExtractor.extract(any(), eq(1)))
			.thenReturn(Optional.of("::date::"))
			.thenReturn(Optional.of("::date::"));
		when(this.textExtractor.extract(any(), eq(2))).thenReturn(Optional.of("::text::"));
		when(this.textExtractor.extract(any(), eq(3))).thenReturn(Optional.of("::amount::"));
		when(this.textExtractor.extract(any(), eq(4))).thenReturn(Optional.of("::fee::"));
		DateExtractor mockDateExtractor = mock(DateExtractor.class);
		when(this.dateFormatDetector.detect(any())).thenReturn(mockDateExtractor);
		when(mockDateExtractor.extract(any())).thenReturn(Optional.of(FakeClock.date(6)));
		when(this.amountExtractor.extract("::amount::")).thenReturn(Optional.of(BigDecimal.ZERO));
		when(this.amountExtractor.extract("::fee::")).thenReturn(Optional.of(BigDecimal.ZERO));

		List<TransactionDraft> transactionDrafts = this.extractor.extract(this.tabularData);

		assertEquals(Collections.emptyList(), transactionDrafts);
	}

	@Test
	void given_no_feeColumn_when_amount_is_zero_then_still_produce_draft() {
		when(this.tabularData.rows(anyInt())).thenReturn(new TabularRowBuilder().buildList(1));
		when(this.projectFileConfiguration.dateColumn()).thenReturn(1);
		when(this.projectFileConfiguration.textColumn()).thenReturn(2);
		when(this.projectFileConfiguration.amountColumn()).thenReturn(3);
		when(this.projectFileConfiguration.feeColumn()).thenReturn(Optional.empty());
		when(this.textExtractor.extract(any(), eq(1)))
			.thenReturn(Optional.of("::date::"))
			.thenReturn(Optional.of("::date::"));
		when(this.textExtractor.extract(any(), eq(2))).thenReturn(Optional.of("::text::"));
		when(this.textExtractor.extract(any(), eq(3))).thenReturn(Optional.of("::amount::"));
		DateExtractor mockDateExtractor = mock(DateExtractor.class);
		when(this.dateFormatDetector.detect(any())).thenReturn(mockDateExtractor);
		when(mockDateExtractor.extract(any())).thenReturn(Optional.of(FakeClock.date(4)));
		when(this.amountExtractor.extract("::amount::")).thenReturn(Optional.of(BigDecimal.ZERO));

		List<TransactionDraft> transactionDrafts = this.extractor.extract(this.tabularData);

		assertEquals(
			List.of(new TransactionDraft(
				Optional.of(FakeClock.date(4)),
				Optional.of("::text::"),
				Optional.of(BigDecimal.ZERO)
			)),
			transactionDrafts
		);
	}

}
