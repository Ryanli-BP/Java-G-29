package uk.ac.ucl.comp0010.group29.controller;

import java.util.Map;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import uk.ac.ucl.comp0010.group29.model.Student;
import uk.ac.ucl.comp0010.group29.repository.StudentRepository;

/**
 * REST controller class to manage Student objects.
 */
@RestController
public class StudentController {
  private final StudentRepository studentRepository;

  /**
   * Instantiates a new Student controller.
   *
   * @param studentRepository the student repository
   */
  public StudentController(StudentRepository studentRepository) {
    this.studentRepository = studentRepository;
  }

  /**
   * Adds new student.
   *
   * @param params the map containing the student ID, first name, last name, username, and email
   * @return the student object created or an error if a problem occurs when creating the student
   */
  @PostMapping(value = "/students/addStudent")
  public ResponseEntity<Student> addStudent(@RequestBody Map<String, String> params) {
    Student student = new Student();
    student.setId(Long.valueOf(params.get("student_id")));
    student.setFirstName(params.get("firstName"));
    student.setLastName(params.get("lastName"));
    student.setUsername(params.get("username"));
    student.setEmail(params.get("email"));
    student = studentRepository.save(student);

    return ResponseEntity.ok(student);
  }

  /**
   * Gets student by ID from the repository.
   *
   * @param id the student ID
   * @return the student or a 404 response if not found
   */
  @GetMapping(value = "/search-students")
  public ResponseEntity<Student> getStudentById(@RequestParam Long id) {
    Optional<Student> student = studentRepository.findById(id);
    return student.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
  }
}
