package es.tatai.accounting.back.domain.model;

import lombok.EqualsAndHashCode;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

import java.util.List;

@RequiredArgsConstructor
@EqualsAndHashCode
@ToString
public class TabularRow {

	private final int rowIndex;
	private final List<String> cells;

	public String getCell(int col) {
		return this.cells.get(col);
	}

	public int cellCount() {
		return this.cells.size();
	}

}
