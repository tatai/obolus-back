package es.tatai.obolus.back.domain.repository;

import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.Account;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AccountRepository {

	List<Account> findAll();

	Optional<Account> find(UUID id);

	Account create(String name) throws ResourceCreateException;

	Account update(UUID id, String name) throws ResourceUpdateException, ResourceNotAvailableException;

	boolean isValid(UUID id);

}
