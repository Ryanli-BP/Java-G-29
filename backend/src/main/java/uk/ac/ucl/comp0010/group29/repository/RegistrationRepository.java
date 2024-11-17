package uk.ac.ucl.comp0010.group29.repository;

import org.springframework.data.repository.CrudRepository;
import uk.ac.ucl.comp0010.group29.model.Registration;

/**
 * The interface Registration repository.
 */
public interface RegistrationRepository extends CrudRepository<Registration, Long> {
}
