package es.tatai.accounting.back;

import jakarta.persistence.Tuple;
import jakarta.persistence.TupleElement;
import lombok.Data;

import java.util.List;

public class TupleBuilder extends Builder<Tuple> {

	@Override
	public Tuple build(int seed) {
		return new TestTuple("::seed-" + seed + "::");
	}

	@Data
	private static class TestTuple implements Tuple {

		private final String seed;

		@Override
		public <X> X get(TupleElement<X> tupleElement) {
			return null;
		}

		@Override
		public <X> X get(String s, Class<X> aClass) {
			return null;
		}

		@Override
		public Object get(String s) {
			return null;
		}

		@Override
		public <X> X get(int i, Class<X> aClass) {
			return null;
		}

		@Override
		public Object get(int i) {
			return null;
		}

		@Override
		public Object[] toArray() {
			return new Object[0];
		}

		@Override
		public List<TupleElement<?>> getElements() {
			return List.of();
		}
	}

}
