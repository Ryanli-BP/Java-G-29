/**
 * Represents a module that a student can register for in the database.
 *
 * @version 1.0
 * @author Ryan
 */

package uk.ac.ucl.comp0010.group29.model;

import jakarta.persistence.*;

@Entity
public class Grade {

  @Id
  @GeneratedValue
  private Long id;           // Database key for Grade

  @ManyToOne
  @JoinColumn(name = "student_id")
  private Student student;

  @OneToOne
  @JoinColumn(name = "module_code")
  private Module module;

  private int score;

  /**
   * Constructor with parameters
   *
   * @param student Student
   * @param module Module
   * @param score Score
   */
  public Grade(Student student, Module module, int score) {
    this.student = student;
    this.module = module;
    this.score = score;
  }

  /**
   * Default constructor
   */
  public Grade() {}

  /** Getters and Setters */

  public Student getStudent() {
    return student;
  }

  public void setStudent(Student student) {
    this.student = student;
  }

  public Module getModule() {
    return module;
  }

  public void setModule(Module module) {
    this.module = module;
  }

  public int getScore() {
    return score;
  }

  public void setScore(int score) {
    this.score = score;
  }

}
