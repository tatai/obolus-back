package es.tatai.accounting.back.domain.service.transaction_extractor;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.domain.model.ProjectFileConfiguration;
import es.tatai.accounting.back.domain.model.TabularData;
import es.tatai.accounting.back.domain.model.TabularRowBuilder;
import es.tatai.accounting.back.domain.model.TransactionDraft;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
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
	private DateExtractor dateExtractor;

	@Mock
	private AmountExtractor amountExtractor;

	@Test
	void given_data_then_load_rows_from_starting_point() {
		when(this.tabularData.rows(anyInt())).thenReturn(new TabularRowBuilder().buildList(6));

		this.extractor.extract(tabularData, new ProjectFileConfiguration(2, 5, 3, 7, "::date-format::", 'q'));

		verify(this.tabularData).rows(2);
	}

	@Test
	void given_rows_then_extract_values_of_all_columns() {
		when(this.tabularData.rows(anyInt()))
			.thenReturn(Arrays.asList(
				new TabularRowBuilder().build(6),
				new TabularRowBuilder().build(2)
			));

		this.extractor.extract(tabularData, new ProjectFileConfiguration(5, 3, 2, 1, "::date-format::", 't'));

		verify(this.textExtractor).extract(new TabularRowBuilder().build(6), 3);
		verify(this.textExtractor).extract(new TabularRowBuilder().build(6), 2);
		verify(this.textExtractor).extract(new TabularRowBuilder().build(6), 1);
		verify(this.textExtractor).extract(new TabularRowBuilder().build(2), 3);
		verify(this.textExtractor).extract(new TabularRowBuilder().build(2), 2);
		verify(this.textExtractor).extract(new TabularRowBuilder().build(2), 1);
	}

	@Test
	void given_rows_when_string_value_of_date_is_available_then_convert_to_date() {
		when(this.tabularData.rows(anyInt()))
			.thenReturn(new TabularRowBuilder().buildList(3));
		when(this.textExtractor.extract(any(), anyInt()))
			.thenReturn(Optional.of("::date-1::"))
			.thenReturn(Optional.of("::text-1::"))
			.thenReturn(Optional.of("::amount-1::"))
			.thenReturn(Optional.of("::date-2::"))
			.thenReturn(Optional.of("::text-2::"))
			.thenReturn(Optional.of("::amount-2::"))
			.thenReturn(Optional.of("::date-3::"))
			.thenReturn(Optional.of("::text-3::"))
			.thenReturn(Optional.of("::amount-3::"));

		this.extractor.extract(tabularData, new ProjectFileConfiguration(9, 7, 2, 1, "::date-format::", 'h'));

		verify(this.dateExtractor).extract("::date-1::");
		verify(this.dateExtractor).extract("::date-2::");
		verify(this.dateExtractor).extract("::date-3::");
	}

	@Test
	void given_rows_when_string_value_of_amount_is_available_then_convert_to_number() {
		when(this.tabularData.rows(anyInt()))
			.thenReturn(new TabularRowBuilder().buildList(1));
		when(this.textExtractor.extract(any(), anyInt()))
			.thenReturn(Optional.of("::date::"))
			.thenReturn(Optional.of("::text::"))
			.thenReturn(Optional.of("::amount::"));

		this.extractor.extract(tabularData, new ProjectFileConfiguration(9, 7, 3, 8, "::date-format::", 'r'));

		verify(this.amountExtractor).extract("::amount::");
	}

	@Test
	void given_rows_when_values_are_available_then_return_transaction_draft() {
		when(this.tabularData.rows(anyInt()))
			.thenReturn(new TabularRowBuilder().buildList(2));
		when(this.textExtractor.extract(any(), anyInt()))
			.thenReturn(Optional.of("::date-1::"))
			.thenReturn(Optional.of("::text-1::"))
			.thenReturn(Optional.of("::amount-1::"))
			.thenReturn(Optional.of("::date-2::"))
			.thenReturn(Optional.of("::text-2::"))
			.thenReturn(Optional.of("::amount-2::"));
		when(this.dateExtractor.extract(any()))
			.thenReturn(Optional.of(FakeClock.date(6)))
			.thenReturn(Optional.of(FakeClock.date(7)));
		when(this.amountExtractor.extract(any()))
			.thenReturn(Optional.of(BigDecimal.valueOf(1.85)))
			.thenReturn(Optional.of(BigDecimal.valueOf(6.20)));

		List<TransactionDraft> transactionDrafts = this.extractor.extract(
			tabularData,
			new ProjectFileConfiguration(6, 4, 8, 3, "::date-format::", 'd')
		);

		assertEquals(
			Arrays.asList(
				new TransactionDraft(
					Optional.of(FakeClock.date(6)),
					Optional.of("::text-1::"),
					Optional.of(BigDecimal.valueOf(1.85))
				),
				new TransactionDraft(
					Optional.of(FakeClock.date(7)),
					Optional.of("::text-2::"),
					Optional.of(BigDecimal.valueOf(6.20))
				)
			),
			transactionDrafts
		);
	}

}

