package es.tatai.obolus.back.domain.repository;

import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.model.Transaction;
import es.tatai.obolus.back.domain.model.TransactionCategoryGroup;
import es.tatai.obolus.back.domain.model.TransactionCreateInput;
import es.tatai.obolus.back.domain.model.TransactionDraft;
import es.tatai.obolus.back.domain.model.TransactionFilter;
import es.tatai.obolus.back.domain.model.TransactionNameGroup;

import java.util.List;

public interface TransactionRepository {

	List<Transaction> findAll(int page, int pageSize, TransactionFilter filter);

	long count(TransactionFilter filter);

	Transaction create(TransactionCreateInput input) throws ResourceCreateException;

	boolean exist(TransactionDraft draft);

	List<TransactionNameGroup> findTrainingNames();

	List<TransactionCategoryGroup> findTrainingCategories();

}
