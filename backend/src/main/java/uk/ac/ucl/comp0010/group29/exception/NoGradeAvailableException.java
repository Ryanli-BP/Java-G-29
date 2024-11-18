package uk.ac.ucl.comp0010.group29.exception;

/**
 * The exception for no grade available.
 */
public class NoGradeAvailableException extends Exception {

  /**
   * Default NoGradeAvailable exception constructor.
   */
  public NoGradeAvailableException() {
    super("No grade available");
  }

  /**
   * Instantiates a new NoGradeAvailable exception.
   *
   * @param string the string
   */
  public NoGradeAvailableException(String string) {
    super(string);
  }
}
