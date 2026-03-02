package es.tatai.accounting.back.domain.service;

import es.tatai.accounting.back.domain.exception.InvalidCsvException;
import es.tatai.accounting.back.domain.model.CsvMappingConfiguration;
import es.tatai.accounting.back.domain.model.Transaction;

import java.util.List;

public interface TransactionExtractor {

	List<Transaction> extract(List<String[]> data, CsvMappingConfiguration configuration) throws InvalidCsvException;

}

