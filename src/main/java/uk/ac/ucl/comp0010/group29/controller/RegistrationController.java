package uk.ac.ucl.comp0010.group29.controller;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import uk.ac.ucl.comp0010.group29.model.Module;
import uk.ac.ucl.comp0010.group29.model.Registration;
import uk.ac.ucl.comp0010.group29.model.Student;
import uk.ac.ucl.comp0010.group29.repository.ModuleRepository;
import uk.ac.ucl.comp0010.group29.repository.RegistrationRepository;
import uk.ac.ucl.comp0010.group29.repository.StudentRepository;

/**
 * Registration controller manages registration objects.
 */
@RestController
public class RegistrationController {
  private final StudentRepository studentRepository;
  private final ModuleRepository moduleRepository;
  private final RegistrationRepository registrationRepository;

  /**
   * Instantiates a new Registration controller.
   *
   * @param studentRepository      the student repository
   * @param moduleRepository       the module repository
   * @param registrationRepository the registration repository
   */
  public RegistrationController(StudentRepository studentRepository,
      ModuleRepository moduleRepository, RegistrationRepository registrationRepository) {
    this.studentRepository = studentRepository;
    this.moduleRepository = moduleRepository;
    this.registrationRepository = registrationRepository;
  }

  /**
   * Add registration response entity.
   *
   * @param params the params
   * @return the response entity
   */
  @PostMapping(value = "/registrations/addRegistration")
  public ResponseEntity<Registration> addRegistration(@RequestBody Map<String, String> params) {
    Student student =
        studentRepository.findById(Long.valueOf(params.get("student_id"))).orElseThrow();
    Module module =
        moduleRepository.findByCode(String.valueOf(params.get("module_code"))).orElseThrow();

    Registration registration = new Registration();
    registration.setStudent(student);
    registration.setModule(module);
    registration = registrationRepository.save(registration);

    return ResponseEntity.ok(registration);
  }

  /**
   * Gets registration by id.
   *
   * @param id the id
   * @return the registration
   */
  @GetMapping(value = "/registrations/{id}")
  public ResponseEntity<Registration> getRegistration(@PathVariable Long id) {
    Registration registration = registrationRepository.findById(id).orElse(null);
    if (registration == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(registration);
  }
}
