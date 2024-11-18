package uk.ac.ucl.comp0010.group29.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.ucl.comp0010.group29.exception.NoGradeAvailableException;
import uk.ac.ucl.comp0010.group29.exception.NoRegistrationException;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

  private Student student;

  @BeforeEach
  void setUp() {
    student = new Student("John", "Doe", "johndoe123", "john.doe@example.com");
  }

  @Test
  void testComputeAverageWithNoGrades() {
    assertThrows(NoGradeAvailableException.class, () -> student.computeAverage());
  }

  @Test
  void testComputeAverageWithGrades() throws NoGradeAvailableException {
    Grade grade1 = new Grade();
    grade1.setScore(85);
    Grade grade2 = new Grade();
    grade2.setScore(90);
    student.addGrade(grade1);
    student.addGrade(grade2);

    assertEquals(87.5f, student.computeAverage(), 0.0001f);
  }

  @Test
  void testAddGrade() {
    Grade grade = new Grade();
    student.addGrade(grade);

    assertEquals(1, student.getGrades().size());
    assertEquals(student, grade.getStudent());
  }

  @Test
  void testGetGradeForModule() throws NoGradeAvailableException {
    Module module = new Module();
    module.setCode("COMP0010");
    Grade grade = new Grade();
    grade.setModule(module);
    student.addGrade(grade);

    assertEquals(grade, student.getGrade(module));
  }

  @Test
  void testGetGradeForModuleNotFound() {
    Module module = new Module();
    module.setCode("COMP0010");

    assertThrows(NoGradeAvailableException.class, () -> student.getGrade(module));
  }

  @Test
  void testRegisterModule() {
    Module module = new Module();
    student.registerModule(module);

    assertEquals(1, student.getRegistrations().size());
  }

  @Test
  void testGetRegistration() throws NoRegistrationException {
    Module module = new Module();
    module.setCode("COMP0011");
    student.registerModule(module);
    Registration registration = student.getRegistration(module);

    assertNotNull(registration);
    assertEquals(module, registration.getModule());
  }

  @Test
  void testGetRegistrationNotFound() {
    Module module = new Module();
    module.setCode("COMP0011");

    assertThrows(NoRegistrationException.class, () -> student.getRegistration(module));
  }
}
