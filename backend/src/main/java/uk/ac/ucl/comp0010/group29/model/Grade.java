package uk.ac.ucl.comp0010.group29.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

/**
 * Represents a module that a student can register for in the database.
 *
 * @version 1.1
 * @author Ryan
 */
@Entity
public class Grade {

  @Id
  @GeneratedValue
  private Long id;           // Database key for Grade

  @ManyToOne
  @JoinColumn(name = "student_id")
  @JsonBackReference
  private Student student;


  @ManyToOne
  @JoinColumn(name = "module_code")
  private Module module;

  private int score;

  /**
   * Constructor with parameters.
   *
   * @param student Student
   * @param module  Module
   * @param score   Score
   */
  public Grade(Student student, Module module, int score) {
    this.student = student;
    this.module = module;
    this.score = score;
  }

  /**
   * Default constructor.
   */
  public Grade() {
  }

  /** Getters and Setters. */
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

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
