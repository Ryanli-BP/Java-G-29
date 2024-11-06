package uk.ac.ucl.comp0010.group29.exception;

public class NoRegistrationException extends Exception {

  public NoRegistrationException() {
    super("No registration available");
  }

  public NoRegistrationException(String string) {
    super(string);
  }
}
