package uk.ac.ucl.comp0010.group29.repository;

import java.util.Optional;
import org.springframework.data.repository.CrudRepository;
import uk.ac.ucl.comp0010.group29.model.Module;

import java.util.Optional;

/**
 * The interface Module repository.
 */
public interface ModuleRepository extends CrudRepository<Module, Long> {
  /**
   * Find by code optional.
   *
   * @param moduleCode the module code
   * @return the optional for use by repository
   */
  Optional<Module> findByCode(String moduleCode);
}
