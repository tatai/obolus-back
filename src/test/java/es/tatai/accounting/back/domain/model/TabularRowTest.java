package es.tatai.accounting.back.domain.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TabularRowTest {

	@Test
	void given_cells_then_return_cell_count() {
		TabularRow row = new TabularRow(6, List.of("::row-0::", "::row-1::", "::row-2::", "::row-3::"));

		assertEquals(4, row.cellCount());
	}

	@Test
	void given_cells_then_return_cell_by_index() {
		TabularRow row = new TabularRow(0, List.of("::first::", "::second::", "::third::"));

		assertEquals("::first::", row.getCell(0));
		assertEquals("::second::", row.getCell(1));
		assertEquals("::third::", row.getCell(2));
	}

	@Test
	void given_index_out_of_bounds_then_expect_error() {
		TabularRow row = new TabularRow(7, List.of("::only-one::"));

		assertThrows(IndexOutOfBoundsException.class, () -> row.getCell(1));
	}

	@Test
	void given_negative_index_then_expect_error() {
		TabularRow row = new TabularRow(3, List.of("::only-one::"));

		assertThrows(IndexOutOfBoundsException.class, () -> row.getCell(-1));
	}

	@Test
	void given_empty_row_then_return_zero_cell_count() {
		TabularRow row = new TabularRow(9, List.of());

		assertEquals(0, row.cellCount());
	}

}
