package uk.ac.ucl.comp0010.group29.exception;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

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
