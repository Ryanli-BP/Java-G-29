package uk.ac.ucl.comp0010.group29.controller;

import java.util.Map;
import org.springframework.http.ResponseEntity;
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
 * REST controller manages registration objects.
 */
@RestController
public class RegistrationController {
  private final StudentRepository studentRepository;
  private final ModuleRepository moduleRepository;
  private final RegistrationRepository registrationRepository;

  /**
   * Instantiates a new Registration controller object.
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
   * Adds a new registration between a student and a module.
   *
   * @param params the map containing the student ID and module code
   * @return the registration object created or an error message if creating registration fails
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
}
