package es.tatai.obolus.back.domain.repository;

import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.Merchant;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MerchantRepository {

	List<Merchant> findAll();

	Optional<Merchant> find(UUID id);

	Optional<Merchant> findByLabel(String label);

	Merchant create(String name) throws ResourceCreateException;

	Merchant update(UUID id, String name) throws ResourceUpdateException, ResourceNotAvailableException;

	boolean isValid(UUID id);

}
