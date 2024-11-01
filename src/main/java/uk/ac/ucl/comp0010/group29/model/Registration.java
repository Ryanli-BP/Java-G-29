package uk.ac.ucl.comp0010.group29.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class Registration {
  @Id
  @GeneratedValue
  private Long id;

  @ManyToOne
  @JoinColumn(name = "student_id")
  private Student student;

  @OneToOne
  @JoinColumn(name = "module_code")
  private Module module;

  public Registration(Student student, Module module) {
    this.student = student;
    this.module = module;
  }

  public Long getId() {
    return id;
  }

  public Long setId(Long id) {
    this.id = id;
  }

  public Student getStudent() {
    return student;
  }

  public Student setStudent(Student student) {
    this.student = student;
  }

  public Module getModule() {
    return module;
  }

  public Module setModule(Module module) {
    this.module = module;
  }
}
