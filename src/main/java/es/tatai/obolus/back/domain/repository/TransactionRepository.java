package es.tatai.obolus.back.domain.repository;

import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceDeleteException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.Transaction;
import es.tatai.obolus.back.domain.model.TransactionCategoryGroup;
import es.tatai.obolus.back.domain.model.TransactionCategoryMonthTotal;
import es.tatai.obolus.back.domain.model.TransactionCreateInput;
import es.tatai.obolus.back.domain.model.TransactionDraft;
import es.tatai.obolus.back.domain.model.TransactionFilter;
import es.tatai.obolus.back.domain.model.TransactionNameGroup;
import es.tatai.obolus.back.domain.model.TransactionUpdateInput;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TransactionRepository {

	List<Transaction> findAll(int page, int pageSize, TransactionFilter filter);

	long count(TransactionFilter filter);

	Optional<Transaction> find(UUID id);

	boolean isValid(UUID id);

	Transaction create(TransactionCreateInput input) throws ResourceCreateException;

	Transaction update(
		UUID id,
		TransactionUpdateInput input
	) throws ResourceUpdateException, ResourceNotAvailableException;

	void delete(UUID id) throws ResourceDeleteException, ResourceNotAvailableException;

	boolean exist(TransactionDraft draft);

	List<TransactionNameGroup> findTrainingNames();

	List<TransactionCategoryGroup> findTrainingCategories();

	List<TransactionCategoryMonthTotal> aggregateCategoryTotalsByMonth(LocalDate fromDate, LocalDate toDate);

}
