package uk.ac.ucl.comp0010.group29.model;

import org.junit.jupiter.api.Test;
import uk.ac.ucl.comp0010.group29.model.Grade;
import uk.ac.ucl.comp0010.group29.model.Student;
import uk.ac.ucl.comp0010.group29.model.Module;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GradeTest {

  @Test
  void testSettersAndGetters() {
    Grade grade = new Grade();
    Student student = new Student();
    Module module = new Module();

    grade.setStudent(student);
    grade.setModule(module);
    grade.setScore(90);
    grade.setId(1L);

    assertEquals(student, grade.getStudent());
    assertEquals(module, grade.getModule());
    assertEquals(90, grade.getScore());
    assertEquals(1L, grade.getId());
  }

  @Test
    void testConstructor() {
        Student student = new Student();
        Module module = new Module();
        Grade grade = new Grade(student, module, 40);

        assertEquals(student, grade.getStudent());
        assertEquals(module, grade.getModule());
        assertEquals(40, grade.getScore());
    }
}
