package uk.ac.ucl.comp0010.group29.controller;

import java.util.Map;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import uk.ac.ucl.comp0010.group29.model.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import uk.ac.ucl.comp0010.group29.repository.StudentRepository;

/**
 * Student controller class to manage HTTPS.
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
   * Add student response entity.
   *
   * @param params the params
   * @return the response entity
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
   * Get student by ID response entity.
   *
   * @param id the student ID
   * @return the response entity
   */
  @GetMapping(value = "/search-students")
  public ResponseEntity<Student> getStudentById(@RequestParam Long id) {
    Optional<Student> student = studentRepository.findById(id);
    return student.map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.notFound().build());
  }
}
