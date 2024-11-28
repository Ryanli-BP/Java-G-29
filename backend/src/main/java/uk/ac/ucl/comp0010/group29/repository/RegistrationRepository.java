package uk.ac.ucl.comp0010.group29.repository;

import org.springframework.data.repository.CrudRepository;
import uk.ac.ucl.comp0010.group29.model.Module;
import uk.ac.ucl.comp0010.group29.model.Registration;
import uk.ac.ucl.comp0010.group29.model.Student;

/**
 * The interface Registration repository.
 */
public interface RegistrationRepository extends CrudRepository<Registration, Long> {
  Registration findByStudentAndModule(Student student, Module module);
}
