package uk.ac.ucl.comp0010.group29.repository;

import java.util.Optional;
import org.springframework.data.repository.CrudRepository;
import uk.ac.ucl.comp0010.group29.model.Module;

/**
 * The Module CRUD repository.
 */
public interface ModuleRepository extends CrudRepository<Module, Long> {
  /**
   * Find the module from repository by module code.
   *
   * @param moduleCode the module code
   * @return the module object
   */
  Optional<Module> findByCode(String moduleCode);
}
