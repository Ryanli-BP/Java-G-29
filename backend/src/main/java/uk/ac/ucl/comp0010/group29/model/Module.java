package uk.ac.ucl.comp0010.group29.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import java.util.List;

/**
 * Represents a module that a student can register for in the database.
 *
 * @version 1.1
 * @author Ryan
 */
@Entity
public class Module {

  @OneToOne(mappedBy = "module")
  Registration registration;

  @OneToMany(mappedBy = "module")
  List<Grade> grade;

  @Id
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
