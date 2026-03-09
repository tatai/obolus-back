package es.tatai.accounting.back.domain.repository;

import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.model.Transaction;
import es.tatai.accounting.back.domain.model.TransactionCreateInput;

public interface TransactionRepository {

	Transaction create(TransactionCreateInput input) throws ResourceCreateException;

}
