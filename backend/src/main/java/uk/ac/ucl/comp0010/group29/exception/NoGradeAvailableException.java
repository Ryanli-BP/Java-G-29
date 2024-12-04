package uk.ac.ucl.comp0010.group29.exception;

/**
 * The exception for when there is no grade available when getting the grade.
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
   * @param string the custom exception message
   */
  public NoGradeAvailableException(String string) {
    super(string);
  }
}
