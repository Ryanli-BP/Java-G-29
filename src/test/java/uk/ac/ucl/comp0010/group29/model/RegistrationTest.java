package uk.ac.ucl.comp0010.group29.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RegistrationTest {

  Registration registration;

  @BeforeEach
  public void beforeEach() {
    registration = new Registration();
  }

  @Test
  public void testSetAndGetId() {
    Long id = 1L;
    registration.setId(id);
    assertEquals(id, registration.getId());
  }

  @Test
  public void testSetAndGetStudent() {
    Student student = new Student();
    registration.setStudent(student);
    assertEquals(student, registration.getStudent());
  }

  @Test
  public void testSetAndGetModule() {
    Module module = new Module();
    registration.setModule(module);
    assertEquals(module, registration.getModule());
  }
}
