package uk.ac.ucl.comp0010.group29.exception;

/**
 * The exception for no registrations.
 */
public class NoRegistrationException extends Exception {

  /**
   * Default new NoRegistration exception instance.
   */
  public NoRegistrationException() {
    super("No registration available");
  }

  /**
   * Instantiates a new NoRegistration exception.
   *
   * @param string the string
   */
  public NoRegistrationException(String string) {
    super(string);
  }
}
