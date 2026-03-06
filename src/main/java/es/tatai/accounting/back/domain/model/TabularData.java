package es.tatai.accounting.back.domain.model;

import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
@EqualsAndHashCode
@ToString
public class TabularData {

	private final List<TabularRow> rows;

	public int rowCount() {
		return this.rows.size();
	}

	public Iterable<TabularRow> rows(int fromIndex) {
		if(fromIndex >= this.rowCount()) {
			throw new IndexOutOfBoundsException(
				"Requested from index " + fromIndex + " but only " + this.rowCount() + " rows available"
			);
		}
		return this.rows.subList(fromIndex, this.rows.size());
	}

	public static class Builder {

		private final List<TabularRow> rows;

		public Builder() {
			this.rows = new ArrayList<>();
		}

		public Builder addRow(TabularRow row) {
			this.rows.add(row);
			return this;
		}

		public TabularData build() {
			return new TabularData(this.rows);
		}
	}

}
