package es.tatai.accounting.back.domain.repository;

import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.exception.ResourceNotAvailableException;
import es.tatai.accounting.back.domain.exception.ResourceUpdateException;
import es.tatai.accounting.back.domain.model.Merchant;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MerchantRepository {

	List<Merchant> findAll();

	Optional<Merchant> find(UUID id);

	Merchant create(String name, String label) throws ResourceCreateException;

	Merchant update(UUID id, String name, String label) throws ResourceUpdateException, ResourceNotAvailableException;

	boolean isValid(UUID id);

}
