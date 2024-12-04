package uk.ac.ucl.comp0010.group29.exception;

/**
 * The exception for when there are no registrations when getting a registration object.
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
   * @param string the custom exception message
   */
  public NoRegistrationException(String string) {
    super(string);
  }
}
