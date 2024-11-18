package uk.ac.ucl.comp0010.group29.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class NoRegistrationExceptionTest {
  @Test
  void testNoRegistrationException() {
    Exception exception = assertThrows(NoRegistrationException.class, () -> {
      throw new NoRegistrationException();
    });
    assertEquals("No registration available", exception.getMessage());
  }

  @Test
  void testNoRegistrationExceptionWithMessage() {
    Exception exception = assertThrows(NoRegistrationException.class, () -> {
      throw new NoRegistrationException("meow");
    });
    assertEquals("meow", exception.getMessage());
  }
}
