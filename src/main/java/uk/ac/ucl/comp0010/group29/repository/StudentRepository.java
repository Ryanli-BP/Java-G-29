package uk.ac.ucl.comp0010.group29.repository;

import org.springframework.data.repository.CrudRepository;
import uk.ac.ucl.comp0010.group29.model.Student;

/**
 * The interface Student repository.
 */
public interface StudentRepository extends CrudRepository<Student, Long> {
}
