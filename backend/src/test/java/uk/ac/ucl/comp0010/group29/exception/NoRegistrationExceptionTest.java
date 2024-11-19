package uk.ac.ucl.comp0010.group29.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class NoRegistrationExceptionTest {
  @Test
  void testNoRegistrationException() {
    Exception exception = Assertions.assertThrows(NoRegistrationException.class, () -> {
      throw new NoRegistrationException();
    });
    Assertions.assertEquals("No registration available", exception.getMessage());
  }

  @Test
  void testNoRegistrationExceptionWithMessage() {
    Exception exception = Assertions.assertThrows(NoRegistrationException.class, () -> {
      throw new NoRegistrationException("meow");
    });
    Assertions.assertEquals("meow", exception.getMessage());
  }
}
