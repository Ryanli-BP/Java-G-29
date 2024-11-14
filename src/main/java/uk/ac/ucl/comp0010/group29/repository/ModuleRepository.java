package uk.ac.ucl.comp0010.group29.repository;

import org.springframework.data.repository.CrudRepository;
import uk.ac.ucl.comp0010.group29.model.Module;

import java.util.Optional;

/**
 * The interface Module repository.
 */
public interface ModuleRepository extends CrudRepository<Module, Long> {
  Optional<Module> findByCode(String code);
}
