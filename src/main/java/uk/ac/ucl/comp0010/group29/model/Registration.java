package uk.ac.ucl.comp0010.group29.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

/**
 * A class for the registration of a student to a module.
 */
@Entity
public class Registration {
  @Id
  @GeneratedValue
  private Long id;

  @ManyToOne
  @JoinColumn(name = "student_id")
  @JsonBackReference
  private Student student;

  @OneToOne
  @JoinColumn(name = "module_code")
  private Module module;

  /**
   * Instantiates a new default Registration object.
   */
  public Registration() {
  }

  /**
   * Instantiates a new Registration.
   *
   * @param student the student
   * @param module  the module
   */
  public Registration(Student student, Module module) {
    this.student = student;
    this.module = module;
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
}
