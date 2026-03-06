package es.tatai.accounting.back.domain.service;

import es.tatai.accounting.back.domain.exception.InvalidTabularDataException;
import es.tatai.accounting.back.domain.model.TabularData;

public interface TabularDataParser {

	TabularData parse(byte[] content, char separator) throws InvalidTabularDataException;

}

