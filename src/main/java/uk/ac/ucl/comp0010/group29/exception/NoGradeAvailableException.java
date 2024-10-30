package uk.ac.ucl.comp0010.group29.exception;
public class NoGradeAvailableException extends Exception {

  public NoGradeAvailableException() {
    super("No grade available");
  }

  public NoGradeAvailableException(String string) {
    super(string);
  }
}
