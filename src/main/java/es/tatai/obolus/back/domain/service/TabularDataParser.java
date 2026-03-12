package es.tatai.obolus.back.domain.service;

import es.tatai.obolus.back.domain.exception.InvalidTabularDataException;
import es.tatai.obolus.back.domain.model.TabularData;

public interface TabularDataParser {

	TabularData parse(byte[] content, char separator) throws InvalidTabularDataException;

}

