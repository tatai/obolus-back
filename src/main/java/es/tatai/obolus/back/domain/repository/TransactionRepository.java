package es.tatai.obolus.back.domain.repository;

import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.model.Transaction;
import es.tatai.obolus.back.domain.model.TransactionCreateInput;
import es.tatai.obolus.back.domain.model.TransactionDateFilter;

import java.util.List;

public interface TransactionRepository {

	List<Transaction> findAll(int page, int pageSize, TransactionDateFilter filter);

	long count(TransactionDateFilter filter);

	Transaction create(TransactionCreateInput input) throws ResourceCreateException;

}
