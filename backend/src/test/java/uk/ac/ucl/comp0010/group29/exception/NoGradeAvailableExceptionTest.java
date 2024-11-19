package uk.ac.ucl.comp0010.group29.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class NoGradeAvailableExceptionTest {
  @Test
  void testNoGradeAvailableException() {
    Exception exception = Assertions.assertThrows(NoGradeAvailableException.class, () -> {
      throw new NoGradeAvailableException();
    });
    Assertions.assertEquals("No grade available", exception.getMessage());
  }

  @Test
  void testNoGradeAvailableExceptionWithMessage() {
    Exception exception = Assertions.assertThrows(NoGradeAvailableException.class, () -> {
      throw new NoGradeAvailableException("meow");
    });
    Assertions.assertEquals("meow", exception.getMessage());
  }
}
