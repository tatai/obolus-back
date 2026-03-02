package es.tatai.accounting.back.domain.service;

import es.tatai.accounting.back.domain.exception.InvalidCsvException;

import java.util.List;

public interface TabularDataParser {

	List<String[]> parse(byte[] content, char separator) throws InvalidCsvException;

}

