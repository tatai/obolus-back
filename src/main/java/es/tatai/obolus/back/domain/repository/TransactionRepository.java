package es.tatai.obolus.back.domain.repository;

import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.model.Transaction;
import es.tatai.obolus.back.domain.model.TransactionCreateInput;

public interface TransactionRepository {

	Transaction create(TransactionCreateInput input) throws ResourceCreateException;

}
