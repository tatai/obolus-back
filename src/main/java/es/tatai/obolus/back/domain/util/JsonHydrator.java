package es.tatai.obolus.back.domain.util;

public interface JsonHydrator {

	<T> T hydrate(String json, Class<T> type) throws HydrationException;

	<T> String dehydrate(T message) throws HydrationException;

}
