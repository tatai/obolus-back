package es.tatai.accounting.back;

import jakarta.persistence.Tuple;
import jakarta.persistence.TupleElement;
import lombok.Data;

import java.util.List;

@Data
public class TestTuple implements Tuple {

	private final List<Object> elements;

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
	@SuppressWarnings("unchecked")
	public <X> X get(int i, Class<X> aClass) {
		return (X)this.elements.get(i);
	}

	@Override
	public Object get(int i) {
		return this.elements.get(i);
	}

	@Override
	public Object[] toArray() {
		return this.elements.toArray();
	}

	@Override
	public List<TupleElement<?>> getElements() {
		return List.of();
	}
}
