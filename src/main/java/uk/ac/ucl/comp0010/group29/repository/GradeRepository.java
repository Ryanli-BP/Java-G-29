package uk.ac.ucl.comp0010.group29.repository;

import org.springframework.data.repository.CrudRepository;
import uk.ac.ucl.comp0010.group29.model.Grade;

public interface GradeRepository extends CrudRepository<Grade, Long> {
}
