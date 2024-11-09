package uk.ac.ucl.comp0010.group29.repository;

import org.springframework.data.repository.CrudRepository;
import uk.ac.ucl.comp0010.group29.model.Registration;

public interface RegistrationRepository extends CrudRepository<Registration, Long> {
}
