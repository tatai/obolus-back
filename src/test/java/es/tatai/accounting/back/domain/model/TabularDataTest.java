package es.tatai.accounting.back.domain.model;

import org.junit.jupiter.api.Test;

import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;

class TabularDataTest {

	@Test
	void given_rows_then_count_rows() {
		TabularData tabularData = new TabularData.Builder()
			.addRow(new TabularRowBuilder().build(5))
			.addRow(new TabularRowBuilder().build(2))
			.addRow(new TabularRowBuilder().build(7))
			.build();

		assertEquals(3, tabularData.rowCount());
	}

	@Test
	void given_rows_then_load_all_rows() {
		TabularData tabularData = new TabularData.Builder()
			.addRow(new TabularRowBuilder().build(5))
			.addRow(new TabularRowBuilder().build(3))
			.addRow(new TabularRowBuilder().build(7))
			.build();

		Iterator<TabularRow> iterator = tabularData.rows(0).iterator();

		assertEquals(new TabularRowBuilder().build(5), iterator.next());
		assertEquals(new TabularRowBuilder().build(3), iterator.next());
		assertEquals(new TabularRowBuilder().build(7), iterator.next());
		assertFalse(iterator.hasNext());
	}

	@Test
	void given_rows_then_load_some_rows() {
		TabularData tabularData = new TabularData.Builder()
			.addRow(new TabularRowBuilder().build(2))
			.addRow(new TabularRowBuilder().build(9))
			.addRow(new TabularRowBuilder().build(6))
			.addRow(new TabularRowBuilder().build(4))
			.build();

		Iterator<TabularRow> iterator = tabularData.rows(2).iterator();

		assertEquals(new TabularRowBuilder().build(6), iterator.next());
		assertEquals(new TabularRowBuilder().build(4), iterator.next());
		assertFalse(iterator.hasNext());
	}

	@Test
	void given_rows_when_load_more_then_available_then_expect_error() {
		TabularData tabularData = new TabularData.Builder()
			.addRow(new TabularRowBuilder().build(2))
			.addRow(new TabularRowBuilder().build(4))
			.build();

		assertThrows(IndexOutOfBoundsException.class, () -> tabularData.rows(3));
	}

}

