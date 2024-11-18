package uk.ac.ucl.comp0010.group29.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;
import uk.ac.ucl.comp0010.group29.exception.NoGradeAvailableException;
import uk.ac.ucl.comp0010.group29.exception.NoRegistrationException;
/**
 * This class represents a student entity in the database.
 *
 * @author Jennifer
 * @version 1.0
 */

@Entity
public class Student {

  /** Initialise Student. */
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String firstName;
  private String lastName;
  private String username;
  private String email;

  @OneToMany(mappedBy = "student")
  @JsonManagedReference
  private List<Grade> grades = new ArrayList<>();

  @OneToMany(mappedBy = "student")
  @JsonManagedReference
  private List<Registration> registrations = new ArrayList<>();

  /**
   * Default constructor.
   */
  public Student() {
  }

  /**
   * Constructor with parameters.
   *
   * @param firstName Student's first name
   * @param lastName  Student's last name
   * @param username  Student's username
   * @param email     Student's email
   */
  public Student(String firstName, String lastName, String username, String email) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.username = username;
    this.email = email;
  }

  /**
   * Computes the average grade of the student.
   *
   * @return The average grade
   * @throws NoGradeAvailableException if no grades are available
   */
  public Float computeAverage() throws NoGradeAvailableException {
    if (grades.isEmpty()) {
      throw new NoGradeAvailableException("No grades available.");
    }
    float sum = 0;
    for (Grade grade : grades) {
      sum += grade.getScore();
    }
    return sum / grades.size();
  }

  /**
   * Adds a grade to the student's list of grades.
   *
   * @param grade The grade to be added
   */
  public void addGrade(Grade grade) {
    grades.add(grade);
    grade.setStudent(this);
  }

  /**
   * Gets the grade for a specific module.
   *
   * @param module The module for which the grade is needed
   * @return The grade for the module
   * @throws NoGradeAvailableException if no grade is available for the module
   */
  public Grade getGrade(Module module) throws NoGradeAvailableException {
    return grades.stream().filter(grade -> grade.getModule().equals(module)).findFirst()
        .orElseThrow(() -> new NoGradeAvailableException(
            "No grade available for module: " + module.getCode()));
  }

  /**
   * Registers the student to a module.
   *
   * @param module The module to be registered to
   */
  public void registerModule(Module module) {
    Registration registration = new Registration(this, module);
    registrations.add(registration);
  }

  /**
   * Gets registration for a specific module.
   *
   * @param module the module
   * @return the registration
   * @throws NoRegistrationException the no registration exception
   */
  public Registration getRegistration(Module module) throws NoRegistrationException {
    return registrations.stream().filter(registration -> registration.getModule().equals(module))
        .findFirst().orElseThrow(() -> new NoRegistrationException(
            "No registration available for module: " + module.getCode()));
  }

  /** Getters and Setters. */

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getFirstName() {
    return firstName;
  }

  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public List<Grade> getGrades() {
    return grades;
  }

  public void setGrades(List<Grade> grades) {
    this.grades = grades;
  }

  public List<Registration> getRegistrations() {
    return registrations;
  }

  public void setRegistrations(List<Registration> registrations) {
    this.registrations = registrations;
  }
}
