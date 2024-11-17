package uk.ac.ucl.comp0010.group29.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

/**
 * Represents a module that a student can register for in the database.
 *
 * @version 1.1
 * @author Ryan
 */
@Entity
public class Module {

  @Id
  @GeneratedValue
  private Long id;           // Database key for Module

  @OneToOne(mappedBy = "module")
  Registration registration;

  @OneToOne(mappedBy = "module")
  Grade grade;

  private String code;       // Unique code of the module
  private String name;       // Name of the module
  private boolean mnc;       // Mandatory non-condonable flag

  /**
   * Default constructor.
   */
  public Module() {
  }

  /**
   * Constructor with parameters.
   *
   * @param code code for Module
   * @param name Module name
   * @param mnc  shows if the module is mandatory non-condonable
   */

  public Module(String code, String name, boolean mnc) {
    this.code = code;
    this.name = name;
    this.mnc = mnc;
  }

  /** Getters and Setters. */
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getCode() {
    return code;
  }

  public void setCode(String code) {
    this.code = code;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public boolean isMandatoryNonCondonable() {
    return mnc;
  }

  public void setMandatoryNonCondonable(boolean mnc) {
    this.mnc = mnc;
  }
}
